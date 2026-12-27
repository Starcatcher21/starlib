package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.function.Supplier;

public record FeaturesRegistry(String modId, Registration<Feature> registration) {
    public <T extends Feature/*? if < 26.3 { */<?> /*? } */> RegistryEntry<T> register(String id, Supplier<T> entry) {
        return this.registration.register(id, entry);
    }
}
