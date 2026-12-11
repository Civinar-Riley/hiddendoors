package com.civinar.hiddendoors.registry;

import com.civinar.hiddendoors.HiddenDoors;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HiddenDoors.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HIDDEN_DOORS_TAB =
            TABS.register("hiddendoors", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.hiddendoors"))
                    .icon(() -> new ItemStack(ModItems.SECRET_DOOR_ITEM.get()))
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }

    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == HIDDEN_DOORS_TAB.getKey()) {
            event.accept(ModItems.SECRET_DOOR_ITEM.get());
            event.accept(ModItems.SECRET_TRAPDOOR_ITEM.get());
        }
    }

    private ModCreativeTabs() {
    }
}
