package com.civinar.hiddendoors.client;

import com.civinar.hiddendoors.HiddenDoors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.extensions.IBakedModelExtension;
import net.neoforged.neoforge.client.model.data.ModelData;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/**
 * A baked model that renders the appearance of whichever block id is carried in
 * ModelData (for placed blocks) or in the item's data component (for the held item).
 *
 * It reuses the vanilla baked model of the source block directly, so the texture is
 * byte-for-byte identical to the source block (zero color difference).
 */
public class DynamicCaptureModel implements BakedModel {
    private final BakedModel fallback;

    public DynamicCaptureModel(BakedModel fallback) {
        this.fallback = fallback;
    }

    @Nullable
    private static BakedModel sourceModel(ResourceLocation blockId) {
        if (blockId == null) {
            return null;
        }
        Block block = BuiltInRegistries.BLOCK.get(blockId);
        if (block == null || block.defaultBlockState().isAir()) {
            return null;
        }
        BlockState state = block.defaultBlockState();
        ModelManager manager = Minecraft.getInstance().getModelManager();
        if (manager == null) {
            return null;
        }
        // Canonical lookup: handles multipart blocks (grass_block, snowy variants,
        // fences, etc.) whose models are not found by a plain state variant name.
        return manager.getBlockModelShaper().getBlockModel(state);
    }

    @Nullable
    private static BakedModel sourceItemModel(ResourceLocation blockId) {
        if (blockId == null) {
            return null;
        }
        Block block = BuiltInRegistries.BLOCK.get(blockId);
        net.minecraft.world.item.Item item = block == null ? null : block.asItem();
        if (item == null || item == net.minecraft.world.item.Items.AIR) {
            return null;
        }
        ModelManager manager = Minecraft.getInstance().getModelManager();
        if (manager == null) {
            return null;
        }
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
        return manager.getModel(ModelResourceLocation.inventory(itemId));
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side,
                                    RandomSource rand) {
        return fallback.getQuads(state, side, rand);
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side,
                                    RandomSource rand, ModelData data, @Nullable RenderType renderType) {
        ResourceLocation captured = data.get(ModelDataKeys.CAPTURED_BLOCK);
        BakedModel model = sourceModel(captured);
        if (model != null) {
            return model.getQuads(state, side, rand, data, renderType);
        }
        return ((IBakedModelExtension) fallback).getQuads(state, side, rand, data, renderType);
    }

    @Override
    public ModelData getModelData(BlockAndTintGetter level, net.minecraft.core.BlockPos pos,
                                  BlockState state, ModelData data) {
        net.minecraft.world.level.block.entity.BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof com.civinar.hiddendoors.block.CaptureBlockEntity cap) {
            ResourceLocation id = cap.getCapturedBlock();
            if (id != null) {
                return data.derive().with(ModelDataKeys.CAPTURED_BLOCK, id).build();
            }
        }
        // Door upper half has no BlockEntity; read the lower half.
        if (state.hasProperty(net.minecraft.world.level.block.DoorBlock.HALF)
                && state.getValue(net.minecraft.world.level.block.DoorBlock.HALF)
                == net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER) {
            net.minecraft.world.level.block.entity.BlockEntity lower = level.getBlockEntity(pos.below());
            if (lower instanceof com.civinar.hiddendoors.block.CaptureBlockEntity cap) {
                ResourceLocation id = cap.getCapturedBlock();
                if (id != null) {
                    return data.derive().with(ModelDataKeys.CAPTURED_BLOCK, id).build();
                }
            }
        }
        return data;
    }

    @Override
    public boolean useAmbientOcclusion() {
        // Fallback only; the renderer uses the ModelData-aware overload below.
        return fallback.useAmbientOcclusion();
    }

    @Override
    public net.neoforged.neoforge.common.util.TriState useAmbientOcclusion(
            BlockState state, ModelData data, @Nullable RenderType renderType) {
        // A captured full cube must render with the same ambient occlusion as the
        // source block. The door fallback model declares "ambientocclusion": false,
        // which would otherwise make captured blocks look brighter than the source.
        ResourceLocation captured = data.get(ModelDataKeys.CAPTURED_BLOCK);
        BakedModel model = sourceModel(captured);
        if (model != null) {
            return model.useAmbientOcclusion() ? net.neoforged.neoforge.common.util.TriState.TRUE
                    : net.neoforged.neoforge.common.util.TriState.FALSE;
        }
        return ((IBakedModelExtension) fallback).useAmbientOcclusion(state, data, renderType);
    }

    @Override
    public boolean usesBlockLight() {
        return true;
    }

    @Override
    public net.neoforged.neoforge.client.ChunkRenderTypeSet getRenderTypes(
            BlockState state, RandomSource rand, ModelData data) {
        ResourceLocation captured = data.get(ModelDataKeys.CAPTURED_BLOCK);
        BakedModel model = sourceModel(captured);
        if (model != null) {
            return model.getRenderTypes(state, rand, data);
        }
        return ((IBakedModelExtension) fallback).getRenderTypes(state, rand, data);
    }

    @Override
    public boolean isGui3d() {
        return fallback.isGui3d();
    }

    @Override
    public boolean isCustomRenderer() {
        return fallback.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return fallback.getParticleIcon();
    }

    @Override
    public ItemOverrides getOverrides() {
        return fallback.getOverrides();
    }

    @Override
    public java.util.List<BakedModel> getRenderPasses(ItemStack stack, boolean fab) {
        ResourceLocation captured = stack.get(com.civinar.hiddendoors.registry.ModDataComponents.CAPTURED_BLOCK);
        BakedModel model = sourceItemModel(captured);
        if (model != null) {
            return java.util.Collections.singletonList(model);
        }
        return ((IBakedModelExtension) fallback).getRenderPasses(stack, fab);
    }
}
