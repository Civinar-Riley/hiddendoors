package com.civinar.hiddendoors;

import com.civinar.hiddendoors.registry.ModBlocks;
import com.civinar.hiddendoors.registry.ModCreativeTabs;
import com.civinar.hiddendoors.registry.ModDataComponents;
import com.civinar.hiddendoors.registry.ModItems;
import com.civinar.hiddendoors.registry.ModBlockEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(HiddenDoors.MODID)
public class HiddenDoors {
    public static final String MODID = "hiddendoors";

    public HiddenDoors(IEventBus modBus) {
        ModDataComponents.register(modBus);
        ModBlocks.register(modBus);
        ModBlockEntities.register(modBus);
        ModItems.register(modBus);
        ModCreativeTabs.register(modBus);

        modBus.addListener(ModCreativeTabs::buildContents);
    }
}
