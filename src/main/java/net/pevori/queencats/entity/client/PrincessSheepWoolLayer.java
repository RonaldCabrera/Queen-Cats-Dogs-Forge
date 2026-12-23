package net.pevori.queencats.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.HumanoidSheepEntity;
import net.pevori.queencats.entity.custom.PrincessSheepEntity;
import software.bernie.geckolib3.renderers.geo.GeoLayerRenderer;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public class PrincessSheepWoolLayer extends GeoLayerRenderer<PrincessSheepEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(QueenCats.MOD_ID, "textures/entity/queen_sheep/humanoid_sheep_wool.png");

    public PrincessSheepWoolLayer(IGeoRenderer<PrincessSheepEntity> entityRendererIn) {
        super(entityRendererIn);
    }

    @Override
    public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn,
                       PrincessSheepEntity entity, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {

        if (entity.isInvisible()){
            return;
        }

        final int COLOR_TRANSITION_TICKS = 25;
        final int TOTAL_COLORS = DyeColor.values().length;

        float red, green, blue;

        if (entity.hasCustomName() && entity.getName().getString().equals("jeb_")) {
            int colorCycleIndex = (entity.getAge() / COLOR_TRANSITION_TICKS) + entity.getId();
            int currentColorIndex = colorCycleIndex % TOTAL_COLORS;
            int nextColorIndex = (colorCycleIndex + 1) % TOTAL_COLORS;

            float progress = ((entity.getAge() % COLOR_TRANSITION_TICKS) + partialTicks) / COLOR_TRANSITION_TICKS;

            float[] current = HumanoidSheepEntity.getRgbColor(DyeColor.byId(currentColorIndex));
            float[] next = HumanoidSheepEntity.getRgbColor(DyeColor.byId(nextColorIndex));

            red = current[0] * (1.0f - progress) + next[0] * progress;
            green = current[1] * (1.0f - progress) + next[1] * progress;
            blue = current[2] * (1.0f - progress) + next[2] * progress;
        } else {
            float[] rgb = HumanoidSheepEntity.getRgbColor(entity.getColor());
            red = rgb[0];
            green = rgb[1];
            blue = rgb[2];
        }

        renderModel(this.getEntityModel(), TEXTURE, matrixStackIn, bufferIn, packedLightIn,
                entity, partialTicks, red, green, blue);
    }
}