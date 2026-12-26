package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;

public record StatusEffectsRegistry(String modid, Registration<MobEffect> registration) {
    public RegistryEntry<MobEffect> register(String path, MobEffect status) {
        final Identifier identifier =Identifier.fromNamespaceAndPath(this.modid, path);
        return new RegistryEntry<MobEffect>(identifier, () -> status);
    }

    public static Holder<MobEffect> getHolder(MobEffect status) {
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(status);
    }
}
