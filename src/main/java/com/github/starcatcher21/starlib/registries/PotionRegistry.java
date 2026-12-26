package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

public record PotionRegistry(String modid, Registration<Potion> registration) {
    public RegistryEntry<Potion> register(
            String name, RegistryEntry<MobEffect> effect, int duration) {
        return registration.register(
                name,
                () -> new Potion(name, new MobEffectInstance(effect.getHolder(BuiltInRegistries.MOB_EFFECT), duration))
        );
    }
}
