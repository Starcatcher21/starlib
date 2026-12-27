package com.github.starcatcher21.starlib.helpers;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

import java.util.function.Function;

//? if fabric {
/*import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
*///? } else {
//? if >= 26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import java.util.Objects;
*///? } else {
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
//? }
//? }

//? if < 26.4 && neoforge {
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
//? }

//? if fabric {
/*@Environment(EnvType.CLIENT)
 *///? }
public final class ParticleProviderHelper {

    private ParticleProviderHelper() {}

    //? if < 26.4 && neoforge {
    private static final List<Consumer<RegisterParticleProvidersEvent>> REGISTRATIONS = new ArrayList<>();
    //? }

    public static <T extends ParticleOptions> void register(
            ParticleType<T> type,
            Function<SpriteSet, ParticleProvider<T>> factory
    ) {
        //? if fabric {
        /*ParticleProviderRegistry.getInstance().register(type, (spriteSet) -> factory.apply(spriteSet));
         *///? } else {
        //? if < 26.4 {
        REGISTRATIONS.add(event -> event.registerSpriteSet(type, spriteSet -> factory.apply(spriteSet)));
        //? } else {
        /*Registry.register(
                BuiltInClientRegistries.PARTICLE_PROVIDER,
                ResourceKey.create(
                        ClientRegistries.PARTICLE_PROVIDER,
                        Objects.requireNonNull(
                                BuiltInRegistries.PARTICLE_TYPE.getKey(type),
                                () -> "Unregistered particle type: " + type
                        )
                ),
                ParticleResources.instantiateSpriteParticleRegistration(type, factory::apply)
        );
        *///? }
        //? }
    }
}
