package com.civinar.hiddendoors.block;

import com.civinar.hiddendoors.registry.ModBlockEntities;
import com.civinar.hiddendoors.registry.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.phys.HitResult;

import javax.annotation.Nullable;

/** A trapdoor that behaves like a vanilla trapdoor but stores a captured block id. */
public class SecretTrapDoorBlock extends TrapDoorBlock implements EntityBlock {
    public SecretTrapDoorBlock(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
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
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof CaptureBlockEntity cap) {
            cap.setCapturedBlock(captured);
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target,
                                       LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(this);
    }
}
