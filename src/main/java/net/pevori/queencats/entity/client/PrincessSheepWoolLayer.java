package net.pevori.queencats.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.DyeColor;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.HumanoidSheepEntity;
import net.pevori.queencats.entity.custom.PrincessSheepEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class PrincessSheepWoolLayer extends GeoRenderLayer<PrincessSheepEntity> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "textures/entity/queen_sheep/humanoid_sheep_wool.png");

    public PrincessSheepWoolLayer(GeoRenderer<PrincessSheepEntity> entityRendererIn) {
        super(entityRendererIn);
    }

    @Override
    public void render(PoseStack poseStack, PrincessSheepEntity animatable, BakedGeoModel bakedModel,
                       RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer,
                       float partialTick, int packedLight, int packedOverlay) {
        final int colorTransitionTicks = 25;
        final int totalColors = DyeColor.values().length;

        float red;
        float green;
        float blue;

        if (animatable.hasCustomName() && "jeb_".equals(animatable.getName().getString())) {
            int colorCycleIndex = (animatable.getAge() / colorTransitionTicks) + animatable.getId();
            int currentColorIndex = colorCycleIndex % totalColors;
            int nextColorIndex = (colorCycleIndex + 1) % totalColors;

            float transitionProgress = ((animatable.getAge() % colorTransitionTicks) + partialTick) / colorTransitionTicks;

            float[] currentColorRgb = HumanoidSheepEntity.getRgbColor(DyeColor.byId(currentColorIndex));
            float[] nextColorRgb = HumanoidSheepEntity.getRgbColor(DyeColor.byId(nextColorIndex));

            red = currentColorRgb[0] * (1.0F - transitionProgress) + nextColorRgb[0] * transitionProgress;
            green = currentColorRgb[1] * (1.0F - transitionProgress) + nextColorRgb[1] * transitionProgress;
            blue = currentColorRgb[2] * (1.0F - transitionProgress) + nextColorRgb[2] * transitionProgress;
        } else {
            float[] defaultColorRgb = HumanoidSheepEntity.getRgbColor(animatable.getColor());
            red = defaultColorRgb[0];
            green = defaultColorRgb[1];
            blue = defaultColorRgb[2];
        }

        int argb = FastColor.ARGB32.color(
                255,
                Math.round(red * 255.0F),
                Math.round(green * 255.0F),
                Math.round(blue * 255.0F)
        );

        RenderType woolRenderType = RenderType.entityCutoutNoCull(TEXTURE);

        this.getRenderer().reRender(
                this.getDefaultBakedModel(animatable),
                poseStack,
                bufferSource,
                animatable,
                woolRenderType,
                bufferSource.getBuffer(woolRenderType),
                partialTick,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                argb
        );

        super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
    }
}