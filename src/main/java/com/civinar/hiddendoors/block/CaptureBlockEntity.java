package com.civinar.hiddendoors.block;

import com.civinar.hiddendoors.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

/** Stores the captured source block id for a placed hidden door/trapdoor. */
public class CaptureBlockEntity extends BlockEntity {
    public static final String KEY_CAPTURED = "captured_block";

    @Nullable
    private ResourceLocation capturedBlock;

    public CaptureBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.CAPTURE_BE.get(), pos, state);
    }

    public CaptureBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Nullable
    public ResourceLocation getCapturedBlock() {
        return capturedBlock;
    }

    public void setCapturedBlock(@Nullable ResourceLocation id) {
        this.capturedBlock = id;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (capturedBlock != null) {
            tag.putString(KEY_CAPTURED, capturedBlock.toString());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.capturedBlock = tag.contains(KEY_CAPTURED)
                ? ResourceLocation.tryParse(tag.getString(KEY_CAPTURED))
                : null;
    }
}
