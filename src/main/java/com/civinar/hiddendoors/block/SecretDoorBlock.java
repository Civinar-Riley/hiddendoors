package com.civinar.hiddendoors.block;

import com.civinar.hiddendoors.registry.ModBlockEntities;
import com.civinar.hiddendoors.registry.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.HitResult;

import javax.annotation.Nullable;

/** A door that behaves exactly like a vanilla door but stores a captured block id. */
public class SecretDoorBlock extends DoorBlock implements EntityBlock {
    public SecretDoorBlock(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
    }

    @Override
    public boolean hasDynamicShape() {
        return true;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CaptureBlockEntity(ModBlockEntities.CAPTURE_BE.get(), pos, state);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        ResourceLocation captured = stack.get(ModDataComponents.CAPTURED_BLOCK);
        if (captured == null) {
            return;
        }
        // Only the lower half stores the data; the upper half reads it via HALF.
        BlockPos lower = state.getValue(HALF) == DoubleBlockHalf.LOWER ? pos : pos.below();
        BlockEntity be = level.getBlockEntity(lower);
        if (be instanceof CaptureBlockEntity capture) {
            capture.setCapturedBlock(captured);
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target,
                                       net.minecraft.world.level.LevelReader level,
                                       BlockPos pos, Player player) {
        // Breaking drops a blank item: appearance is intentionally lost.
        return new ItemStack(this);
    }
}
