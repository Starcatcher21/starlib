package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public record DataComponentTypeRegistry(String modid, Registration<DataComponentType<?>> registration) {

    public <W>RegistryEntry<DataComponentType<W>> register(String name, DataComponentType<W> type) {
        return registration.register(name, () -> type);
    }
}
