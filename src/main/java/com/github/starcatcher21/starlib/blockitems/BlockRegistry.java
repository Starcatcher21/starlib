package com.github.starcatcher21.starlib.blockitems;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public record BlockRegistry(String MOD_ID, Registration<Block> BLOCKS, Registration<Item> ITEMS) {
    private static final Map<Identifier, Block> INSTANCE_CACHE = new ConcurrentHashMap<>();

    public static void cacheBlock(Identifier id, Block block) {
        if (id != null && block != null) {
            INSTANCE_CACHE.put(id, block);
        }
    }

    public static Block getRaw(RegistryEntry<? extends Block> supplier) {
        if (supplier == null) return null;
        Identifier id = supplier.id();
        if (id != null) {
            Block cached = INSTANCE_CACHE.get(id);
            if (cached != null) return cached;
        }
        return supplier.get();
    }

    static Block getRawBlock(RegistryEntry<?> supplier) {
        Block cached = INSTANCE_CACHE.get(supplier.id());
        return cached != null ? cached : (Block) supplier.get();
    }

    public RegistryEntry<Block> register(String path, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        RegistryEntry<Block> blockSupplier = registerWoItem(path, factory, settings);

        Identifier identifier =Identifier.fromNamespaceAndPath(MOD_ID, path);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, identifier);

        ITEMS.register(path, () -> new BlockItem(getRaw(blockSupplier), new Item.Properties()/*? if >= 26.1 { */.useBlockDescriptionPrefix().setId(itemKey)/*? } */));

        return blockSupplier;
    }

    public RegistryEntry<Block> registerWoItem(String path, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        Identifier identifier =Identifier.fromNamespaceAndPath(MOD_ID, path);
        ResourceKey<Block> registryKey = ResourceKey.create(Registries.BLOCK, identifier);

        return BLOCKS.register(path, () -> {
            Block block = factory.apply(settings/*? if >= 26.1 { */ .setId(registryKey) /*? } */);
            INSTANCE_CACHE.put(identifier, block);
            return block;
        });
    }
}
