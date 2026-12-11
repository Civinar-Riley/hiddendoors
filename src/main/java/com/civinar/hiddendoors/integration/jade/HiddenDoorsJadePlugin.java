package com.civinar.hiddendoors.integration.jade;

import com.civinar.hiddendoors.block.SecretDoorBlock;
import com.civinar.hiddendoors.block.SecretTrapDoorBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/** Optional Jade integration. Only loaded when Jade is present. */
@WailaPlugin("hiddendoors")
public class HiddenDoorsJadePlugin implements IWailaPlugin {

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.addConfig(JadeDisguiseProvider.ID, true);
        registration.registerBlockComponent(JadeDisguiseProvider.INSTANCE, SecretDoorBlock.class);
        registration.registerBlockComponent(JadeDisguiseProvider.INSTANCE, SecretTrapDoorBlock.class);
    }
}
