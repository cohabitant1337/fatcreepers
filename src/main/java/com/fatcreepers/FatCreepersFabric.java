package com.fatcreepers;

//? if fabric {
import com.fatcreepers.entity.FatCreeper;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;

import static com.fatcreepers.FatCreepersCommon.*;

public class FatCreepersFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        LOGGER.info("Hello Fabric world!");

        Registry.register(BuiltInRegistries.ENTITY_TYPE, FAT_CREEPER_KEY, FAT_CREEPER);
        Registry.register(BuiltInRegistries.ITEM, BURGER_KEY, BURGER);
        Registry.register(BuiltInRegistries.ITEM, FAT_CREEPER_SPAWN_EGG_KEY, FAT_CREEPER_SPAWN_EGG);

        FabricDefaultAttributeRegistry.register(FAT_CREEPER, FatCreeper.createAttributes());

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
            entries.accept(BURGER);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(FAT_CREEPER_SPAWN_EGG);
        });

        //? if !release
        LOGGER.warn("I'm still a template!");

        //? if fapi: <0.100
        //LOGGER.info("Fabric API is old on this version");
    }
}
//?}