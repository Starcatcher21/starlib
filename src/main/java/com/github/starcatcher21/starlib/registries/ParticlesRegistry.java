package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

public record ParticlesRegistry(String modid, Registration<ParticleType<?>> registration) {

    public <W extends ParticleType<?>>RegistryEntry<W> register(String name, W type) {
        return registration.register(name, () -> type);
    }
}
