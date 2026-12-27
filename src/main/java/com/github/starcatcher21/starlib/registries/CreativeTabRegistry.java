package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.item.CreativeModeTab;

import java.util.function.Consumer;

public final class CreativeTabRegistry {

    private CreativeTabRegistry() {}

    public static CreativeModeTab create(Consumer<CreativeModeTab.Builder> configurer) {
        CreativeModeTab.Builder builder = new CreativeModeTab.Builder(CreativeModeTab.Row.TOP, 0);
        configurer.accept(builder);
        return builder.build();
    }
}
