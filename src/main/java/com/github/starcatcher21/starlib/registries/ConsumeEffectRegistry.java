package com.github.starcatcher21.starlib.registries;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
//? if >= 26.1 {
import net.minecraft.world.item.consume_effects.ConsumeEffect;
//? }

public record ConsumeEffectRegistry(String modId,
        //? if >= 26.1 {
        Registration<ConsumeEffect.Type<?>
        //? } else {
        /*Registration<?
        *///? }
        > registration) {
    //? if >= 26.1 {
    public <T extends ConsumeEffect> RegistryEntry<ConsumeEffect.Type<T>> register(String id, MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> packetCodec) {
        return this.registration.register(id, () -> new ConsumeEffect.Type<>(codec, packetCodec));
    }
    //? } else {
    /*public RegistryEntry<?> register(String id, MapCodec<?> codec, StreamCodec<?, ?> packetCodec) {
        return RegistryEntry.of(Identifier.fromNamespaceAndPath(this.modId, id), codec);
    }
    *///? }
}
