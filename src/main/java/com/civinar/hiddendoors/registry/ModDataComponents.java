package com.civinar.hiddendoors.registry;

import com.civinar.hiddendoors.HiddenDoors;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModDataComponents {
    private static final DeferredRegister.DataComponents COMPONENTS =
            DeferredRegister.createDataComponents(HiddenDoors.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> CAPTURED_BLOCK =
            COMPONENTS.registerComponentType("captured_block",
                    builder -> builder
                            .persistent(ResourceLocation.CODEC)
                            .networkSynchronized(ResourceLocation.STREAM_CODEC));

    public static void register(IEventBus bus) {
        COMPONENTS.register(bus);
    }

    private ModDataComponents() {
    }
}
