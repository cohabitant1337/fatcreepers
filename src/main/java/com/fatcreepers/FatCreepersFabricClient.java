package com.fatcreepers;

//? if fabric {
import com.fatcreepers.client.FatCreeperModel;
import com.fatcreepers.client.FatCreeperRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class FatCreepersFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(FatCreeperModel.LAYER_LOCATION, FatCreeperModel::createBodyLayer);
        EntityRendererRegistry.register(FatCreepersCommon.FAT_CREEPER, FatCreeperRenderer::new);
    }
}
//?}
