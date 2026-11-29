package com.fatcreepers.entity;

import com.fatcreepers.FatCreepersCommon;
import com.fatcreepers.mixin.CreeperAccessor;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;

public class FatCreeper extends Creeper {
    public static final double MAX_HEALTH = 30.0;
    public static final double MOVEMENT_SPEED = 0.1875;
    public static final int EXPLOSION_RADIUS = 5;

    public FatCreeper(EntityType<? extends FatCreeper> entityType, Level level) {
        super(entityType, level);
        ((CreeperAccessor) this).setExplosionRadius(EXPLOSION_RADIUS);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Creeper.createAttributes()
            .add(Attributes.MAX_HEALTH, MAX_HEALTH)
            .add(Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED);
    }

    public void spawnBurgerExplosionParticles() {
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                new ItemParticleOption(ParticleTypes.ITEM, FatCreepersCommon.BURGER),
                this.getX(),
                this.getY() + 0.8,
                this.getZ(),
                80,
                0.8,
                0.6,
                0.8,
                0.25
            );
        }
    }
}
