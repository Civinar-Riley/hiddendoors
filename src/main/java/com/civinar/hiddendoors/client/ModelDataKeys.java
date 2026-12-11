package com.civinar.hiddendoors.client;

import net.neoforged.neoforge.client.model.data.ModelProperty;

public final class ModelDataKeys {
    /** Carries the captured source block id into the dynamic baked model. */
    public static final ModelProperty<net.minecraft.resources.ResourceLocation> CAPTURED_BLOCK =
            new ModelProperty<>();

    private ModelDataKeys() {
    }
}
