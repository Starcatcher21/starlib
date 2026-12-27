package com.github.starcatcher21.starlib.registries;

import com.google.common.collect.ImmutableSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public record POITypeRegistry(String modId, Registration<PoiType> registration) {
    public ResourceKey<PoiType> registerPOIKey(String name) {
        return ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, Identifier.fromNamespaceAndPath(this.modId, name));
    }

    public RegistryEntry<PoiType> registerPOI(String name, Supplier<? extends Block> block, int ticketCount, int searchDistance) {
        return this.registration.register(name, () -> new PoiType(
                        ImmutableSet.copyOf(block.get().getStateDefinition().getPossibleStates()), ticketCount,
                        searchDistance
                )
        );
    }
}
