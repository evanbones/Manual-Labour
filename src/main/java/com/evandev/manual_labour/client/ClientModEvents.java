package com.evandev.manual_labour.client;

import com.evandev.manual_labour.Constants;
import com.evandev.manual_labour.client.renderer.LateFluidRenderType;
import com.evandev.manual_labour.client.renderer.MortarRenderer;
import com.evandev.manual_labour.client.renderer.WorkstoneRenderer;
import com.evandev.manual_labour.compat.create.CreateCompat;
import com.evandev.manual_labour.compat.ponder.ManualLabourPonderPlugin;
import com.evandev.manual_labour.config.ModConfig;
import com.evandev.manual_labour.registry.ModBlockEntities;
import net.createmod.ponder.foundation.PonderIndex;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterRenderBuffersEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.WORKSTONE.get(), WorkstoneRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MORTAR.get(), MortarRenderer::new);
        CreateCompat.client().registerRenderers(event);
    }

    @SubscribeEvent
    public static void registerRenderBuffers(RegisterRenderBuffersEvent event) {
        event.registerRenderBuffer(LateFluidRenderType.TYPE);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        if (!ModConfig.get().enablePonders) return;
        PonderIndex.addPlugin(new ManualLabourPonderPlugin());
    }

    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(ModToolModels.LADLE);
        event.register(ModToolModels.PESTLE);
        CreateCompat.client().registerAdditionalModels(event);
    }

    @SubscribeEvent
    public static void onRenderFrame(RenderFrameEvent.Pre event) {
        CreateCompat.client().onRenderFrame(event.getPartialTick());
    }
}
