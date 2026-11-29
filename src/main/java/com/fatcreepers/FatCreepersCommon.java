package com.fatcreepers;

import com.fatcreepers.entity.FatCreeper;
import com.fatcreepers.item.BurgerItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FatCreepersCommon {
    public static final String MOD_ID = "fatcreepers";
    /**This logger is used to write text to the console and the log file.
     * It is considered best practice to use your mod id as the logger's name.
     * That way, it's clear which mod wrote info, warnings, and errors.
     */
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final String VERSION = /*$ mod_version*/ "1.0.0";
    public static final String MINECRAFT = /*$ minecraft*/ "26.2";

    public static final ResourceKey<CreativeModeTab> SPAWN_EGGS_TAB = ResourceKey.create(
        Registries.CREATIVE_MODE_TAB,
        Identifier.withDefaultNamespace("spawn_eggs")
    );

    public static final ResourceKey<EntityType<?>> FAT_CREEPER_KEY = ResourceKey.create(
        Registries.ENTITY_TYPE,
        id(MOD_ID, "fat_creeper")
    );

    public static final EntityType<FatCreeper> FAT_CREEPER = EntityType.Builder
        .of(FatCreeper::new, MobCategory.MONSTER)
        .sized(0.9F, 1.7F)
        .clientTrackingRange(8)
        .build(FAT_CREEPER_KEY);

    public static final ResourceKey<Item> BURGER_KEY = ResourceKey.create(
        Registries.ITEM,
        id(MOD_ID, "burger")
    );

    public static final FoodProperties BURGER_FOOD_PROPERTIES = new FoodProperties.Builder()
        .nutrition(8)
        .saturationModifier(0.8f)
        .build();

    public static final Item BURGER = new BurgerItem(
        new Item.Properties()
            .setId(BURGER_KEY)
            .food(
                BURGER_FOOD_PROPERTIES,
                Consumables.defaultFood()
                    .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SLOWNESS, 200, 0)))
                    .build()
            )
    );

    public static final ResourceKey<Item> FAT_CREEPER_SPAWN_EGG_KEY = ResourceKey.create(
        Registries.ITEM,
        id(MOD_ID, "fat_creeper_spawn_egg")
    );

    public static final Item FAT_CREEPER_SPAWN_EGG = new SpawnEggItem(
        new Item.Properties().setId(FAT_CREEPER_SPAWN_EGG_KEY).spawnEgg(FAT_CREEPER)
    );

    /**
     * Adapts to the {@link Identifier} changes introduced in 1.21.
     */
    public static Identifier id(String namespace, String path) {
        //? if <1.21 {
        /*return new Identifier(namespace, path);
         *///?} else
        return Identifier.fromNamespaceAndPath(namespace, path);
    }
}
