package com.fatcreepers.item;

import com.fatcreepers.FatCreepersCommon;
import com.fatcreepers.entity.FatCreeper;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class BurgerItem extends Item {
    public BurgerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(
        ItemStack stack,
        Player player,
        LivingEntity interactionTarget,
        InteractionHand hand
    ) {
        if (interactionTarget.getType() != EntityTypes.CREEPER || !(interactionTarget instanceof Creeper creeper)) {
            return super.interactLivingEntity(stack, player, interactionTarget, hand);
        }

        if (player.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (player.level() instanceof ServerLevel serverLevel && creeper.isAlive() && !creeper.isRemoved()) {
            FatCreeper fatCreeper = FatCreepersCommon.FAT_CREEPER.create(serverLevel, EntitySpawnReason.CONVERSION);
            if (fatCreeper != null) {
                fatCreeper.setPos(creeper.position());
                fatCreeper.setYRot(creeper.getYRot());
                fatCreeper.setXRot(creeper.getXRot());
                fatCreeper.yBodyRot = creeper.yBodyRot;
                fatCreeper.yHeadRot = creeper.yHeadRot;

                if (creeper.hasCustomName()) {
                    fatCreeper.setCustomName(creeper.getCustomName());
                    fatCreeper.setCustomNameVisible(creeper.isCustomNameVisible());
                }
                if (creeper.isPersistenceRequired()) {
                    fatCreeper.setPersistenceRequired();
                }

                creeper.discard();
                serverLevel.addFreshEntity(fatCreeper);

                serverLevel.playSound(
                    null,
                    fatCreeper.getX(),
                    fatCreeper.getY(),
                    fatCreeper.getZ(),
                    SoundEvents.GENERIC_EAT.value(),
                    SoundSource.NEUTRAL,
                    1.0F,
                    1.0F
                );

                serverLevel.sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM, this),
                    fatCreeper.getX(),
                    fatCreeper.getY() + 1.0,
                    fatCreeper.getZ(),
                    20,
                    0.35,
                    0.35,
                    0.35,
                    0.1
                );

                stack.consume(1, player);
                return InteractionResult.SUCCESS;
            }
        }

        return super.interactLivingEntity(stack, player, interactionTarget, hand);
    }
}
