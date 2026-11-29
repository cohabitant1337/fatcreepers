package com.fatcreepers;

//? if neoforge {
/*import com.fatcreepers.client.FatCreeperModel;
import com.fatcreepers.client.FatCreeperRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class FatCreepersNeoForgeClient {
    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(EntityRenderersEvent.RegisterLayerDefinitions.class, event -> {
            event.registerLayerDefinition(FatCreeperModel.LAYER_LOCATION, FatCreeperModel::createBodyLayer);
        });
        modEventBus.addListener(EntityRenderersEvent.RegisterRenderers.class, event -> {
            event.registerEntityRenderer(FatCreepersCommon.FAT_CREEPER, FatCreeperRenderer::new);
        });
    }
}
*///?}
