package com.github.starcatcher21.starlib.blockitems;

import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public record RegistryEntry<T>(Identifier id, Supplier<? extends T> supplier) implements Supplier<T> {
    @Override
    public T get() {
        return supplier.get();
    }
}