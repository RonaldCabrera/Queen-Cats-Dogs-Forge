package net.pevori.queencats.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.QueenSheepEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class QueenSheepRenderer extends GeoEntityRenderer<QueenSheepEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "textures/entity/queen_sheep/humanoid_sheep.png");

    public QueenSheepRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new QueenSheepModel());
        addRenderLayer(new QueenSheepWoolLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(QueenSheepEntity instance) {
        return TEXTURE;
    }
}