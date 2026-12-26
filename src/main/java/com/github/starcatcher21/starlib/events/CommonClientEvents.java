package com.github.starcatcher21.starlib.events;

import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

//? if neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
*///? }

//? if neoforge && < 26.4 {
/*import net.neoforged.neoforge.client.event.EntityRenderersEvent;
*///? }

//? if neoforge && >= 26.4 {
/*import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.client.core.registries.ClientRegistries;
*///? }

//? if fabric {
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? }

//? if fabric && < 26.4 {
/*import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
*///? }

//? if fabric && >= 26.4 {
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
//? }

public final class CommonClientEvents {
    private CommonClientEvents() {}

    private static final List<Consumer<Minecraft>> CLIENT_TICK_END = new CopyOnWriteArrayList<>();
    private static final List<Runnable> CLIENT_SETUP = new CopyOnWriteArrayList<>();
    private static boolean setupFired = false;

    //? if neoforge && < 26.4 {
    /*private static final List<Consumer<EntityRenderersEvent.RegisterRenderers>> NEO_RENDERERS =
            new CopyOnWriteArrayList<>();
    *///? }
    //? if fabric && < 26.4 {
    /*private static final List<Runnable> FABRIC_RENDERERS = new CopyOnWriteArrayList<>();
     *///? }

    // 26.4+：NeoForge 的 RegisterEvent 队列
    //? if neoforge && >= 26.4 {
    /*private static final List<Consumer<RegisterEvent>> NEO_RENDERERS_264 = new CopyOnWriteArrayList<>();
    *///? }

    public static void onClientTickEnd(Consumer<Minecraft> listener) {
        CLIENT_TICK_END.add(listener);
    }

    public static void onClientSetup(Runnable listener) {
        if (setupFired) listener.run();
        else CLIENT_SETUP.add(listener);
    }

    //? if neoforge && >= 26.4 {
    /*public static <T extends Entity> void registerEntityRenderer(
            RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> provider) {
        NEO_RENDERERS_264.add(event -> {
            if (event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) {
                event.register(ClientRegistries.ENTITY_RENDERER,
                        entityType.getId(),
                        () -> provider);
            }
        });
    }

    public static <T extends BlockEntity> void registerBlockEntityRenderer(
            RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, ?> provider) {
        NEO_RENDERERS_264.add(event -> {
            if (event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) {
                event.register(ClientRegistries.BLOCK_ENTITY_RENDERER,
                        blockEntityType.getId(),
                        () -> provider);
            }
        });
    }
    *///? }

    //? if neoforge && < 26.4 {
    /*public static <T extends Entity> void registerEntityRenderer(
            RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> provider) {
        NEO_RENDERERS.add(event -> event.registerEntityRenderer(entityType.get(), provider));
    }

    public static <T extends BlockEntity> void registerBlockEntityRenderer(
            RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T
                    //? if > 1.21.1 {
                    , ?
                    //? }
                    > provider) {
        NEO_RENDERERS.add(event -> event.registerBlockEntityRenderer(blockEntityType.get(), provider));
    }
    *///? }

    //? if fabric && >= 26.4 {
    public static <T extends Entity> void registerEntityRenderer(
            RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> factory) {
        EntityRenderers.register(
                (net.minecraft.core.WritableRegistry<EntityRendererProvider<?>>)
                        ClientRegistries.ENTITY_RENDERER,
                entityType.get(), factory);
    }

    public static <T extends BlockEntity> void registerBlockEntityRenderer(
            RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, ?> factory) {
        BlockEntityRenderers.register(
                (net.minecraft.core.WritableRegistry<BlockEntityRendererProvider<?, ?>>)
                        ClientRegistries.BLOCK_ENTITY_RENDERER,
                blockEntityType.get(), factory);
    }
    //? }

    //? if fabric && < 26.4 {
    
    /*public static <T extends Entity> void registerEntityRenderer(
            RegistryEntry<EntityType<T>> entityType, EntityRendererProvider<T> factory) {
        FABRIC_RENDERERS.add(() -> EntityRendererRegistry.register(entityType.get(), factory));
    }

    public static <T extends BlockEntity> void registerBlockEntityRenderer(
            RegistryEntry<BlockEntityType<T>> blockEntityType, BlockEntityRendererProvider<T, ?> factory) {
        FABRIC_RENDERERS.add(() -> BlockEntityRendererRegistry.register(blockEntityType.get(), factory));
    }
    *///? }

    public static void init(
            //? if neoforge {
            /*IEventBus modBus
            *///? }
    ) {
        //? if neoforge && < 26.4 {
        /*modBus.addListener(CommonClientEvents::onNeoClientSetup);
        modBus.addListener(CommonClientEvents::onNeoRegisterRenderers);
        *///? }
        //? if neoforge && >= 26.4 {
        /*modBus.addListener(CommonClientEvents::onNeoClientSetup);
        modBus.addListener(CommonClientEvents::onNeoRegisterEvent);
        *///? }

        //? if neoforge {
        /*// ClientTickEvent.Post 在所有 NeoForge 版本中都通过 NeoForge.EVENT_BUS 监听
        NeoForge.EVENT_BUS.addListener(CommonClientEvents::onNeoClientTickEnd);
        *///? }

        //? if fabric {
        // Fabric：init 在 onInitializeClient 内调用，渲染器队列直接刷出
        //? if < 26.4 {
        /*for (var r : FABRIC_RENDERERS) r.run();
        FABRIC_RENDERERS.clear();
        *///? }
        ClientTickEvents.END_CLIENT_TICK.register(CommonClientEvents::onFabricClientTickEnd);
        fireSetup();
        //? }
    }

    private static void fireSetup() {
        if (setupFired) return;
        setupFired = true;
        for (var l : CLIENT_SETUP) l.run();
        CLIENT_SETUP.clear();
    }

    //? if neoforge {
    /*private static void onNeoClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(CommonClientEvents::fireSetup);
    }

    private static void onNeoClientTickEnd(ClientTickEvent.Post event) {
        for (var l : CLIENT_TICK_END) l.accept(Minecraft.getInstance());
    }
    *///? }

    //? if neoforge && < 26.4 {
    /*private static void onNeoRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        for (var l : NEO_RENDERERS) l.accept(event);
        NEO_RENDERERS.clear();
    }
    *///? }

    //? if neoforge && >= 26.4 {
    /*private static void onNeoRegisterEvent(RegisterEvent event) {
        for (var r : NEO_RENDERERS_264) r.accept(event);
        NEO_RENDERERS_264.clear();
    }
    *///? }

    //? if fabric {
    private static void onFabricClientTickEnd(Minecraft client) {
        for (var l : CLIENT_TICK_END) l.accept(client);
    }
    //? }
}
