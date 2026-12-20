package com.itmecasey.thoroughchests.item;

import com.itmecasey.thoroughchests.ChestLevel;
import com.itmecasey.thoroughchests.ModContent;
import com.itmecasey.thoroughchests.block.TcChestBlock;
import com.itmecasey.thoroughchests.block.TcChestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CopperChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** A card that moves a chest exactly one level up, to the level named by the card. The contents stay. */
public class UpgradeCardItem extends Item {
    private final ChestLevel target;

    public UpgradeCardItem(ChestLevel target, Properties properties) {
        super(properties.stacksTo(16));
        this.target = target;
    }

    public ChestLevel target() {
        return target;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        Player player = context.getPlayer();
        if (state.getBlock() instanceof TcChestBlock chest) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (!target.upgradesFrom(chest.level())) {
                if (player != null) {
                    AugmentItem.say(player, Component.translatable("message.thoroughchests.wrong_card", target.title()));
                }
                return InteractionResult.FAIL;
            }
            if (TcChestBlock.upgrade(level, pos, target)) {
                if (player == null || !player.hasInfiniteMaterials()) {
                    context.getItemInHand().shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.FAIL;
        }
        boolean vanillaCopper = state.getBlock() instanceof CopperChestBlock;
        boolean vanillaChest = state.getBlock() instanceof ChestBlock && !vanillaCopper;
        if ((target == ChestLevel.COPPER && vanillaChest) || (target == ChestLevel.IRON && vanillaCopper)) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (upgradeVanillaChest(level, pos, state, target)) {
                if (player == null || !player.hasInfiniteMaterials()) {
                    context.getItemInHand().shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.FAIL;
        }
        return InteractionResult.PASS;
    }

    /** Replaces a placed vanilla chest or copper chest with a Thorough Chest of the target level, preserving its contents. */
    private static boolean upgradeVanillaChest(Level world, BlockPos pos, BlockState old, ChestLevel target) {
        BlockEntity oldEntity = world.getBlockEntity(pos);
        if (!(oldEntity instanceof Container oldContainer)) {
            return false;
        }
        int count = oldContainer.getContainerSize();
        ItemStack[] saved = new ItemStack[count];
        for (int i = 0; i < count; i++) {
            saved[i] = oldContainer.getItem(i).copy();
        }
        oldContainer.clearContent();
        BlockState freshState = ModContent.chest(target).defaultBlockState();
        if (old.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
            freshState = freshState.setValue(TcChestBlock.FACING, old.getValue(BlockStateProperties.HORIZONTAL_FACING));
        }
        if (old.hasProperty(BlockStateProperties.WATERLOGGED)) {
            freshState = freshState.setValue(TcChestBlock.WATERLOGGED, old.getValue(BlockStateProperties.WATERLOGGED));
        }
        world.setBlock(pos, freshState, 3);
        if (world.getBlockEntity(pos) instanceof TcChestBlockEntity fresh) {
            for (int i = 0; i < saved.length && i < fresh.getContainerSize(); i++) {
                fresh.setItem(i, saved[i]);
            }
            fresh.setChanged();
        }
        world.playSound(null, pos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.5F, 1.4F);
        return true;
    }
}
