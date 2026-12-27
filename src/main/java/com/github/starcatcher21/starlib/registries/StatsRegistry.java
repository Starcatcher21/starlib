package com.github.starcatcher21.starlib.registries;

import net.minecraft.resources.Identifier;

public record StatsRegistry(String modId, Registration<Identifier> registration) {
    public RegistryEntry<Identifier> register(String id) {
        Identifier identifier =Identifier.fromNamespaceAndPath(this.modId, id);
        return registration.register(id, () -> identifier);
    }
}
