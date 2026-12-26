package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.function.Supplier;

public record EntityTypeRegistry(String modid, Registration<EntityType<?>> registration) {

    public <W extends Entity>RegistryEntry<EntityType<W>> register(String name, Supplier<EntityType<W>> type) {
        return registration.register(name, type);
    }
}
