package com.civinar.hiddendoors.registry;

import com.civinar.hiddendoors.HiddenDoors;
import com.civinar.hiddendoors.block.SecretDoorBlock;
import com.civinar.hiddendoors.block.SecretTrapDoorBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(HiddenDoors.MODID);

    public static final DeferredBlock<SecretDoorBlock> SECRET_DOOR =
            BLOCKS.register("secret_door", () -> new SecretDoorBlock(
                    BlockSetType.OAK,
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .strength(3.0F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()
            ));

    public static final DeferredBlock<SecretTrapDoorBlock> SECRET_TRAPDOOR =
            BLOCKS.register("secret_trapdoor", () -> new SecretTrapDoorBlock(
                    BlockSetType.OAK,
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .strength(3.0F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()
            ));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }

    private ModBlocks() {
    }
}
