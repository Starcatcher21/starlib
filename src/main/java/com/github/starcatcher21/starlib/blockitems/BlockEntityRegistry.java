package com.github.starcatcher21.starlib.blockitems;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;
import java.util.function.Supplier;

public record BlockEntityRegistry(String MOD_ID, DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES) {
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> RegistrySupplier<BlockEntityType<T>> register(
            String name,
            BlockEntityType.BlockEntitySupplier<T> factory,
            Supplier<? extends Block> blockSupplier) {

        return BLOCK_ENTITIES.register(Identifier.fromNamespaceAndPath(MOD_ID, name), () -> {
            Block block = (blockSupplier instanceof RegistrySupplier<?> regSup)
                    ? BlockRegistry.getRaw((RegistrySupplier<Block>) regSup)
                    : blockSupplier.get();
            //? if >= 26.1 {
            return new BlockEntityType<>(factory, Collections.singleton(block));
            //? } else {
            /*return BlockEntityType.Builder.of(factory, block).build(null);
            *///? }
        });
    }
}
