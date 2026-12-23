package net.pevori.queencats.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.HumanoidSheepEntity;
import net.pevori.queencats.entity.custom.PrincessSheepEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class PrincessSheepWoolLayer extends GeoRenderLayer<PrincessSheepEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(QueenCats.MOD_ID, "textures/entity/queen_sheep/humanoid_sheep_wool.png");

    public PrincessSheepWoolLayer(GeoRenderer<PrincessSheepEntity> entityRendererIn) {
        super(entityRendererIn);
    }

    @Override
    public void render(PoseStack poseStack, PrincessSheepEntity animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        float blue;
        float green;
        float red;

        final int COLOR_TRANSITION_TICKS = 25;
        final int TOTAL_COLORS = DyeColor.values().length;

        if (animatable.hasCustomName() && animatable.getName().getString().equals("jeb_")) {
            int colorCycleIndex = (animatable.getAge() / COLOR_TRANSITION_TICKS) + animatable.getId();
            int currentColorIndex = colorCycleIndex % TOTAL_COLORS;
            int nextColorIndex = (colorCycleIndex + 1) % TOTAL_COLORS;

            float transitionProgress = ((animatable.getAge() % COLOR_TRANSITION_TICKS) + partialTick) / COLOR_TRANSITION_TICKS;

            float[] currentColorRGB = HumanoidSheepEntity.getRgbColor(DyeColor.byId(currentColorIndex));
            float[] nextColorRGB = HumanoidSheepEntity.getRgbColor(DyeColor.byId(nextColorIndex));

            red = currentColorRGB[0] * (1.0f - transitionProgress) + nextColorRGB[0] * transitionProgress;
            green = currentColorRGB[1] * (1.0f - transitionProgress) + nextColorRGB[1] * transitionProgress;
            blue = currentColorRGB[2] * (1.0f - transitionProgress) + nextColorRGB[2] * transitionProgress;

        }
        else {
            float[] defaultColorRGB = HumanoidSheepEntity.getRgbColor(animatable.getColor());
            red = defaultColorRGB[0];
            green = defaultColorRGB[1];
            blue = defaultColorRGB[2];
        }

        var woolRenderType = RenderType.entityCutoutNoCull(TEXTURE);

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
                red,
                green,
                blue,
                1.0F);

        super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
    }
}