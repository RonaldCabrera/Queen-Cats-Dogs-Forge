package net.pevori.queencats.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.PrincessSheepEntity;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class PrincessSheepRenderer extends GeoEntityRenderer<PrincessSheepEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(QueenCats.MOD_ID, "textures/entity/queen_sheep/humanoid_sheep.png");

    public PrincessSheepRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PrincessSheepModel());
        addLayer(new PrincessSheepWoolLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(PrincessSheepEntity instance) {
        return TEXTURE;
    }
}
