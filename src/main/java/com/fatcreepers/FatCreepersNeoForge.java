package com.fatcreepers;

//? if neoforge {
/*import com.fatcreepers.entity.FatCreeper;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import static com.fatcreepers.FatCreepersCommon.*;

@Mod(MOD_ID)
public class FatCreepersNeoForge {
    public FatCreepersNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Hello NeoForge world!");

        modEventBus.addListener(RegisterEvent.class, event -> {
            event.register(Registries.ENTITY_TYPE, helper -> {
                helper.register(FAT_CREEPER_KEY, FAT_CREEPER);
            });
            event.register(Registries.ITEM, helper -> {
                helper.register(BURGER_KEY, BURGER);
                helper.register(FAT_CREEPER_SPAWN_EGG_KEY, FAT_CREEPER_SPAWN_EGG);
            });
        });

        modEventBus.addListener(EntityAttributeCreationEvent.class, event -> {
            event.put(FAT_CREEPER, FatCreeper.createAttributes().build());
        });

        modEventBus.addListener(BuildCreativeModeTabContentsEvent.class, event -> {
            if (CreativeModeTabs.FOOD_AND_DRINKS.equals(event.getTabKey())) {
                event.accept(BURGER);
            } else if (CreativeModeTabs.SPAWN_EGGS.equals(event.getTabKey())) {
                event.accept(FAT_CREEPER_SPAWN_EGG);
            }
        });

        if (ModLoaderAccess.INSTANCE.isClient()) {
            FatCreepersNeoForgeClient.init(modEventBus);
        }

        //? if !release
        LOGGER.warn("I'm still a template!");
    }
}
*///?}