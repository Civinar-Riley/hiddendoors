package com.civinar.hiddendoors.client;

import com.civinar.hiddendoors.block.CaptureBlockEntity;
import com.civinar.hiddendoors.registry.ModBlocks;
import com.civinar.hiddendoors.registry.ModDataComponents;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import javax.annotation.Nullable;

/**
 * Forwards vanilla tint colors (biome grass/foliage, etc.) to the captured block's
 * appearance. Without this, tinted blocks such as grass_block render white on our
 * doors because the renderer asks BlockColors using OUR block state, which has no
 * registered color handler.
 */
@EventBusSubscriber(modid = com.civinar.hiddendoors.HiddenDoors.MODID,
        bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CaptureColorHandlers {
    private static BlockColors blockColors;
    private static ItemColors itemColors;

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        blockColors = event.getBlockColors();
        event.register(CaptureColorHandlers::blockTint,
                ModBlocks.SECRET_DOOR.get(), ModBlocks.SECRET_TRAPDOOR.get());
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        itemColors = event.getItemColors();
        event.register(CaptureColorHandlers::itemTint,
                com.civinar.hiddendoors.registry.ModItems.SECRET_DOOR_ITEM.get(),
                com.civinar.hiddendoors.registry.ModItems.SECRET_TRAPDOOR_ITEM.get());
    }

    private static int blockTint(BlockState state, @Nullable BlockAndTintGetter level,
                                 @Nullable BlockPos pos, int tintIndex) {
        ResourceLocation id = capturedId(level, pos, state);
        if (id == null || blockColors == null) {
            return -1;
        }
        Block source = BuiltInRegistries.BLOCK.get(id);
        if (source == null) {
            return -1;
        }
        BlockState sourceState = source.defaultBlockState();
        if (level == null || pos == null) {
            return blockColors.getColor(sourceState, (net.minecraft.world.level.Level) null, null, tintIndex);
        }
        return blockColors.getColor(sourceState, level, pos, tintIndex);
    }

    private static int itemTint(ItemStack stack, int tintIndex) {
        ResourceLocation id = stack.get(ModDataComponents.CAPTURED_BLOCK);
        if (id == null || itemColors == null) {
            return -1;
        }
        Block source = BuiltInRegistries.BLOCK.get(id);
        if (source == null) {
            return -1;
        }
        ItemStack sourceStack = new ItemStack(source);
        return itemColors.getColor(sourceStack, tintIndex);
    }

    @Nullable
    private static ResourceLocation capturedId(@Nullable BlockAndTintGetter level,
                                               @Nullable BlockPos pos, BlockState state) {
        if (level == null || pos == null) {
            return null;
        }
        net.minecraft.world.level.block.entity.BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof CaptureBlockEntity cap && cap.getCapturedBlock() != null) {
            return cap.getCapturedBlock();
        }
        // Door upper half has no BlockEntity; read from the lower half.
        if (state.hasProperty(net.minecraft.world.level.block.DoorBlock.HALF)
                && state.getValue(net.minecraft.world.level.block.DoorBlock.HALF)
                == net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER) {
            net.minecraft.world.level.block.entity.BlockEntity lower = level.getBlockEntity(pos.below());
            if (lower instanceof CaptureBlockEntity cap && cap.getCapturedBlock() != null) {
                return cap.getCapturedBlock();
            }
        }
        return null;
    }

    private CaptureColorHandlers() {
    }
}
