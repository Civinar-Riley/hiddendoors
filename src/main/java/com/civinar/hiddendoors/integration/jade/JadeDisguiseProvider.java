package com.civinar.hiddendoors.integration.jade;

import com.civinar.hiddendoors.block.CaptureBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

/** Shows the block this hidden door is disguised as. */
public class JadeDisguiseProvider implements IBlockComponentProvider {

    public static final JadeDisguiseProvider INSTANCE = new JadeDisguiseProvider();
    public static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath("hiddendoors", "disguise");

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        if (accessor.getBlockEntity() instanceof CaptureBlockEntity cap) {
            ResourceLocation id = cap.getCapturedBlock();
            if (id != null) {
                Block block = BuiltInRegistries.BLOCK.get(id);
                Component name = block != null
                        ? block.getName()
                        : Component.literal(id.toString());
                tooltip.add(Component.translatable("hiddendoors.jade.disguise", name));
            } else {
                tooltip.add(Component.translatable("hiddendoors.jade.blank"));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return ID;
    }
}
