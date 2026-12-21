package com.itmecasey.thoroughchests.client;

import com.itmecasey.thoroughchests.ModContent;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderTypes;

/**
 * The augment overlay: a flat 4x4 plate on the front face of the chest body in the lower-left corner (seen from the player facing the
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
        // Fixed to the chest body: front face (z 15), lower-left corner (x 2..6, y 1..5).
        root.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(0, 0).addBox(2.0F, 1.0F, 15.0F, 4.0F, 4.0F, 0.25F), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(Float open) {
        super.setupAnim(open);
        this.plate.xRot = 0.0F;
    }
}
