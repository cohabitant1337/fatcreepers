package com.fatcreepers.mixin;

import com.fatcreepers.FatCreepersCommon;
import com.fatcreepers.entity.FatCreeper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public class CreeperMixin {
    @Inject(method = "finalizeSpawn", at = @At("HEAD"))
    private void onFinalizeSpawn(
        ServerLevelAccessor levelAccessor,
        DifficultyInstance difficulty,
        //? if >= 1.21.2 {
        EntitySpawnReason spawnReason,
        //?} else {
        /*MobSpawnType spawnReason,
        *///?}
        SpawnGroupData spawnGroupData,
        CallbackInfoReturnable<SpawnGroupData> cir
    ) {
        if ((Object) this instanceof Creeper self && self.getClass() == Creeper.class) {
            var level = self.level();
            if (!level.isClientSide() && level.getRandom().nextFloat() < 0.05F && level instanceof ServerLevel serverLevel) {
                FatCreeper fatCreeper = FatCreepersCommon.FAT_CREEPER.create(serverLevel, spawnReason);
                if (fatCreeper != null) {
                    fatCreeper.snapTo(self.getX(), self.getY(), self.getZ(), self.getYRot(), self.getXRot());
                    fatCreeper.finalizeSpawn(levelAccessor, difficulty, spawnReason, spawnGroupData);
                    serverLevel.addFreshEntity(fatCreeper);
                    self.discard();
                }
            }
        }
    }
}

