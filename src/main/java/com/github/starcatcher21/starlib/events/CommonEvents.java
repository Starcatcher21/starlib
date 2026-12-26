package com.github.starcatcher21.starlib.events;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

//? if neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
*///? }

//? if fabric {
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
//? }

public final class CommonEvents {

    private CommonEvents() {}

    private static final List<Consumer<MinecraftServer>> ABOUT_TO_START  = new CopyOnWriteArrayList<>();
    private static final List<Consumer<MinecraftServer>> STARTED         = new CopyOnWriteArrayList<>();
    private static final List<Runnable>                  SETUP           = new CopyOnWriteArrayList<>();
    private static final List<Consumer<ServerLevel>>     LEVEL_TICK_POST = new CopyOnWriteArrayList<>();
    private static final List<Consumer<MinecraftServer>> SERVER_TICK_POST = new CopyOnWriteArrayList<>();

    private static boolean setupFired = false;

    public static void onServerAboutToStart(Consumer<MinecraftServer> listener) {
        ABOUT_TO_START.add(listener);
    }

    public static void onServerStarted(Consumer<MinecraftServer> listener) {
        STARTED.add(listener);
    }

    public static void onSetup(Runnable listener) {
        if (setupFired) {
            listener.run();
        } else {
            SETUP.add(listener);
        }
    }

    public static void onServerLevelTickPost(Consumer<ServerLevel> listener) {
        LEVEL_TICK_POST.add(listener);
    }

    public static void onServerTickPost(Consumer<MinecraftServer> listener) {
        SERVER_TICK_POST.add(listener);
    }

    public static void init(
            //? if neoforge {
            /*IEventBus modBus
            *///? }
    ) {
        //? if neoforge {
        /*modBus.addListener(CommonEvents::onCommonSetup);
        NeoForge.EVENT_BUS.addListener(CommonEvents::onServerAboutToStartEvent);
        NeoForge.EVENT_BUS.addListener(CommonEvents::onServerStartedEvent);
        NeoForge.EVENT_BUS.addListener(CommonEvents::onLevelTickPostEvent);
        NeoForge.EVENT_BUS.addListener(CommonEvents::onServerTickPostEvent);
        *///? }

        //? if fabric {
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            fireSetup();
            for (var l : ABOUT_TO_START) l.accept(server);
        });
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            for (var l : STARTED) l.accept(server);
        });
        //? if >= 26.1 {
        ServerTickEvents.END_LEVEL_TICK.register(serverLevel -> {
        //?} else {
        /*ServerTickEvents.END_WORLD_TICK.register(serverLevel -> {
        *///?}
            for (var l : LEVEL_TICK_POST) l.accept(serverLevel);
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (var l : SERVER_TICK_POST) l.accept(server);
        });
        //?}
    }

    private static void fireSetup() {
        if (setupFired) return;
        setupFired = true;
        for (var l : SETUP) l.run();
        SETUP.clear();
    }

    //? if neoforge {
    /*private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(CommonEvents::fireSetup);
    }

    private static void onServerAboutToStartEvent(ServerAboutToStartEvent event) {
        for (var l : ABOUT_TO_START) l.accept(event.getServer());
    }

    private static void onServerStartedEvent(ServerStartedEvent event) {
        for (var l : STARTED) l.accept(event.getServer());
    }

    private static void onLevelTickPostEvent(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            for (var l : LEVEL_TICK_POST) l.accept(serverLevel);
        }
    }

    private static void onServerTickPostEvent(ServerTickEvent.Post event) {
        for (var l : SERVER_TICK_POST) l.accept(event.getServer());
    }
    *///?}
}
