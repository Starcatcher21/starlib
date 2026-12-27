package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public record RegistryEntry<T>(Identifier id, Supplier<? extends T> supplier) implements Supplier<T> {

    public RegistryEntry {
        if (id == null) {
            throw new IllegalArgumentException("RegistryEntry id must not be null");
        }
        if (supplier == null) {
            throw new IllegalArgumentException("RegistryEntry supplier must not be null");
        }
    }


    @Override
    public T get() {
        return supplier.get();
    }
    public Holder<T> getHolder(Registry<T> registry) {
        return registry.wrapAsHolder(supplier.get());
    }
    public Identifier getId() {
        return id;
    }
    public static <T> RegistryEntry<T> of(Identifier id, T value) {
        return new RegistryEntry<>(id, () -> value);
    }
}
