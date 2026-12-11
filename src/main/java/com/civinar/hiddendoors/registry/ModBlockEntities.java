package com.civinar.hiddendoors.registry;

import com.civinar.hiddendoors.HiddenDoors;
import com.civinar.hiddendoors.block.CaptureBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> BE_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, HiddenDoors.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CaptureBlockEntity>> CAPTURE_BE =
            BE_TYPES.register("capture", () -> BlockEntityType.Builder.of(
                    CaptureBlockEntity::new,
                    ModBlocks.SECRET_DOOR.get(),
                    ModBlocks.SECRET_TRAPDOOR.get()
            ).build(null));

    public static void register(IEventBus bus) {
        BE_TYPES.register(bus);
    }

    private ModBlockEntities() {
    }
}
