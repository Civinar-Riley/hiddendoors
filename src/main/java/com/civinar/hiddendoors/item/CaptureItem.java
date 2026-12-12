package com.civinar.hiddendoors.item;

import com.civinar.hiddendoors.HiddenDoors;
import com.civinar.hiddendoors.registry.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import java.util.List;
import java.util.Set;

/** A blank hidden-door BlockItem. Shift+right-click a block to capture its appearance. */
public class CaptureItem extends BlockItem {
    /**
     * Full cubes whose model is tinted by the environment (biome grass/foliage color).
     * They are rejected because the captured appearance would need client-side color
     * forwarding, which this mod intentionally does not provide.
     */
    private static final Set<Block> ENVIRONMENT_TINTED = Set.of(Blocks.GRASS_BLOCK);

    public CaptureItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.isSecondaryUseActive()) {
            Level level = context.getLevel();
            if (level.isClientSide) {
                return InteractionResult.SUCCESS;
            }
            BlockPos pos = context.getClickedPos();
            BlockState state = level.getBlockState(pos);
            if (!isCapturable(state)) {
                return InteractionResult.PASS;
            }
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
            context.getItemInHand().set(ModDataComponents.CAPTURED_BLOCK, id);
            return InteractionResult.SUCCESS;
        }
        return super.useOn(context);
    }

    /** Only full opaque cubes with collision; excludes air, fluids and utility blocks. */
    private static boolean isCapturable(BlockState state) {
        Block block = state.getBlock();
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
        String path = id.getPath();
        if (id.getNamespace().equals(HiddenDoors.MODID)) {
            return false;
        }
        if (state.isAir() || state.hasBlockEntity()) {
            return false;
        }
        FluidState fluid = state.getFluidState();
        if (!fluid.isEmpty() && fluid.getType() != Fluids.EMPTY) {
            return false;
        }
        if (path.contains("barrier") || path.contains("command_block")
                || path.contains("structure_block") || path.contains("air")) {
            return false;
        }
        if (ENVIRONMENT_TINTED.contains(block)) {
            return false;
        }
        return state.canOcclude();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        ResourceLocation captured = stack.get(ModDataComponents.CAPTURED_BLOCK);
        if (captured != null) {
            tooltip.add(Component.translatable("hiddendoors.tooltip.captured", captured.toString()));
        } else {
            tooltip.add(Component.translatable("hiddendoors.tooltip.blank"));
        }
    }
}
