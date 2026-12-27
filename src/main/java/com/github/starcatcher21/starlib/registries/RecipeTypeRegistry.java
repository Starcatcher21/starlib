package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public record RecipeTypeRegistry(String modId, Registration<RecipeType<?>> registration, Registration<RecipeSerializer<?>> serializerRegistration) {
    @SuppressWarnings("unchecked")
    public  <T extends Recipe<?>> RegistryEntry<RecipeType<T>> registerType(String id) {
        return (RegistryEntry<RecipeType<T>>) (RegistryEntry<?>)
                registration.register(id, () -> new RecipeType<T>() {
                    @Override
                    public int hashCode() {
                        return super.hashCode();
                    }
                });
    }

    @SuppressWarnings("unchecked")
    public  <T extends Recipe<?>> RegistryEntry<RecipeSerializer<T>> registerSerializer(
            String id, RecipeSerializer<T> serializer) {
        return (RegistryEntry<RecipeSerializer<T>>) (RegistryEntry<?>)
                serializerRegistration.register(id, () -> serializer);
    }

}
