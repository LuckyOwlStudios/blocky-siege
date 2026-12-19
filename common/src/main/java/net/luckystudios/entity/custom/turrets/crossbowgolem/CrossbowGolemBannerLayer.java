package net.luckystudios.entity.custom.turrets.crossbowgolem;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Draws the banner a crossbow golem wears (head slot) standing on the back of its turret, turning with it,
 * the way a pillager captain carries one. A hanging golem carries it on the underside, hanging down.
 */
public class CrossbowGolemBannerLayer extends RenderLayer<CrossbowGolemEntity, CrossbowGolemModel<CrossbowGolemEntity>> {

    public CrossbowGolemBannerLayer(RenderLayerParent<CrossbowGolemEntity, CrossbowGolemModel<CrossbowGolemEntity>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, CrossbowGolemEntity golem,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        ItemStack banner = golem.getItemBySlot(EquipmentSlot.HEAD);
        if (banner.isEmpty() || golem.isInvisible()) return;
        poseStack.pushPose();
        getParentModel().translateToTurret(poseStack);
        // Model space is in blocks with Y pointing down; the top of the turret box is 13 pixels up, its back 16 pixels behind.
        if (golem.isHanging()) {
            poseStack.translate(0.0F, 1.0F / 16.0F, 13.0F / 16.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        } else {
            poseStack.translate(0.0F, -13.0F / 16.0F, 13.0F / 16.0F);
        }
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.scale(0.625F, -0.625F, -0.625F);
        poseStack.translate(0.0F, 0.5F, 0.0F);
        Minecraft.getInstance().getItemRenderer().renderStatic(golem, banner, ItemDisplayContext.HEAD, false,
                poseStack, buffer, golem.level(), packedLight, OverlayTexture.NO_OVERLAY, golem.getId());
        poseStack.popPose();
    }
}
