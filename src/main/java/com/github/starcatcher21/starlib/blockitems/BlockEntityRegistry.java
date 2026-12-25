package com.github.starcatcher21.starlib.blockitems;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;
import java.util.function.Supplier;

public record BlockEntityRegistry(String MOD_ID, Registration<BlockEntityType<?>> BLOCK_ENTITIES) {
    public <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> register(
            String name,
            BlockEntityType.BlockEntitySupplier<T> factory,
            Supplier<? extends Block> blockSupplier) {

        return BLOCK_ENTITIES.register(name, () -> {
            Block block = (blockSupplier instanceof RegistryEntry<?> regSup)
                    ? BlockRegistry.getRawBlock(regSup)
                    : blockSupplier.get();
            //? if >= 26.1 {
            return new BlockEntityType<>(factory, Collections.singleton(block));
            //? } else {
            /*return BlockEntityType.Builder.of(factory, block).build(null);
            *///? }
        });
    }
}
