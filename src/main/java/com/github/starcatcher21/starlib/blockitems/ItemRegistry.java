package com.github.starcatcher21.starlib.blockitems;

import com.github.starcatcher21.starlib.helpers.BlockItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public record ItemRegistry(String MOD_ID, DeferredRegister<Item> ITEMS) {
    public RegistrySupplier<Item> register(String path, Function<Item.Properties, Item> factory, java.util.function.Supplier<Item.Properties> settingsSupplier) {
        //? if >= 26.1 {
        Identifier identifier =Identifier.fromNamespaceAndPath(MOD_ID, path);
        ResourceKey<Item> registryKey = ResourceKey.create(Registries.ITEM, identifier);
        //? }
        return ITEMS.register(path, () -> {
            return factory.apply(settingsSupplier.get()
                            //? if >= 26.1 {
                            .setId(registryKey)
                    //? }
            );
        });
    }

    public RegistrySupplier<Item> register(String path, Function<Item.Properties, Item> factory, Item.Properties settings) {
        return register(path, factory, () -> settings);
    }

    public static Function<Item.Properties, Item> createBlockItemWithUniqueName(RegistrySupplier<Block> block) {
        return settings -> new BlockItem(block, settings);
    }
}
