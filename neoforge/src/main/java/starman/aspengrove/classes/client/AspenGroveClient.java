package starman.aspengrove.classes.client;

import starman.aspengrove.AspenGrove;
import starman.aspengrove.classes.*;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.client.event.*;

import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.resources.Identifier;

import java.util.List;

@EventBusSubscriber(Dist.CLIENT)
public class AspenGroveClient {

    @SubscribeEvent
    public static void registerBlockTintSources(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(
                List.of(BlockTintSources.grass()),
                AspenGroveBlocks.HONEYFLOWER.get()
        );
    }

    public static final ModelLayerLocation ASPEN_BOAT_LAYER =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(AspenGrove.MOD_ID, "boat/aspen"), "main");

    public static final ModelLayerLocation ASPEN_CHEST_BOAT_LAYER =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(AspenGrove.MOD_ID, "chest_boat/aspen"), "main");

    private static final DeferredClientRegister.EntityRenderers ENTITY_RENDERERS =
            new DeferredClientRegister.EntityRenderers(AspenGrove.MOD_ID);

    public AspenGroveClient(IEventBus modEventBus) {
        ENTITY_RENDERERS.register(modEventBus);
        modEventBus.addListener(this::registerLayerDefinitions);
    }

    public void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ASPEN_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ASPEN_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
    }

    static {
        ENTITY_RENDERERS.registerRenderer(AspenGroveEntities.ASPEN_BOAT,
                context -> new AspenBoatRenderer(context, ASPEN_BOAT_LAYER));
        ENTITY_RENDERERS.registerRenderer(AspenGroveEntities.ASPEN_CHEST_BOAT,
                context -> new AspenBoatRenderer(context, ASPEN_CHEST_BOAT_LAYER));
    }
}