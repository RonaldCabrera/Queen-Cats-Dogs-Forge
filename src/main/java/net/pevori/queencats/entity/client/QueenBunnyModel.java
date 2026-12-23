package net.pevori.queencats.entity.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.QueenBunnyEntity;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class QueenBunnyModel extends GeoModel<QueenBunnyEntity> {
    @Override
    public ResourceLocation getModelResource(QueenBunnyEntity object) {
        if(object.hasItemInSlot(EquipmentSlot.CHEST)){
            return ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "geo/humanoid_bunny_armor.geo.json");
        }

        return ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "geo/humanoid_bunny.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(QueenBunnyEntity object) {
        return QueenBunnyRenderer.LOCATION_BY_VARIANT.get(object.getVariant());
    }

    @Override
    public ResourceLocation getAnimationResource(QueenBunnyEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "animations/humanoid_bunny.animation.json");
    }

    @Override
    public void setCustomAnimations(QueenBunnyEntity animatable, long instanceId, AnimationState<QueenBunnyEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        GeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * ((float) Math.PI / 180F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 180F));
        }
    }
}
