package com.itmecasey.thoroughchests.client;

import com.itmecasey.thoroughchests.ModContent;
import java.util.EnumSet;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.Direction;

/**
 * The augment overlay: a flat 3x3 plate on the front face of the chest body in the lower-left corner (seen from the player facing the
 * chest), staying fixed when the lid opens. Its front face carries the augment's design.
 */
public class AugmentPlateModel extends Model<Float> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ModContent.id("augment_plate"), "main");
    private final ModelPart plate;

    public AugmentPlateModel(ModelPart root) {
        super(root, RenderTypes::entityCutoutCull);
        this.plate = root.getChild("plate");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        // Fixed to the chest body: just in front of its front face (z 15), lower-left corner (x 2..5, y 1..4). Only that side is drawn.
        // The design is at 24,0 of the 192x192 sheet, which is 8,0 of this 64x64 layer: offset 2 plus width 4 plus twice the depth 1. The 4x4 box is scaled to 3x3.
        root.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(2, -1).addBox(0.0F, 0.0F, -1.0F, 4.0F, 4.0F, 1.0F, EnumSet.of(Direction.SOUTH)),
                PartPose.offset(2.0F, 1.0F, 15.1F).withScale(0.75F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(Float open) {
        super.setupAnim(open);
        this.plate.xRot = 0.0F;
    }
}
