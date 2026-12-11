package com.civinar.hiddendoors.client;

import com.civinar.hiddendoors.HiddenDoors;
import com.civinar.hiddendoors.registry.ModBlocks;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

import java.util.Map;

/** Client-only model wiring. Kept in a separate class so servers never load it. */
@EventBusSubscriber(modid = HiddenDoors.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientRegistration {

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        Map<ModelResourceLocation, net.minecraft.client.resources.model.BakedModel> models = event.getModels();

        // Wrap our two block models with the dynamic appearance model.
        wrapBlockModel(models, ModBlocks.SECRET_DOOR.getId());
        wrapBlockModel(models, ModBlocks.SECRET_TRAPDOOR.getId());
    }

    private static void wrapBlockModel(
            Map<ModelResourceLocation, net.minecraft.client.resources.model.BakedModel> models,
            net.minecraft.resources.ResourceLocation blockId) {
        for (Map.Entry<ModelResourceLocation, net.minecraft.client.resources.model.BakedModel> entry
                : models.entrySet()) {
            if (entry.getKey().id().equals(blockId) && entry.getValue() != null) {
                entry.setValue(new DynamicCaptureModel(entry.getValue()));
            }
        }
    }

    private ClientRegistration() {
    }
}
