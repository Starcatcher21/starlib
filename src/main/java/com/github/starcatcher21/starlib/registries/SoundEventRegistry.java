package com.github.starcatcher21.starlib.registries;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public record SoundEventRegistry(String modid, Registration<SoundEvent> registration) {
    public RegistryEntry<SoundEvent> register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(modid, path);
        return registration.register(path, () -> SoundEvent.createVariableRangeEvent(id));
    }
}
