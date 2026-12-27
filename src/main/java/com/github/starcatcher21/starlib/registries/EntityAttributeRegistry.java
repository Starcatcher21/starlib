package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.function.Supplier;

//? if neoforge {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import java.util.ArrayList;
import java.util.List;
//? } else {
/*import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
*///? }

public class EntityAttributeRegistry {

    //? if neoforge {
    private static final List<Pending> PENDING = new ArrayList<>();

    public static <T extends LivingEntity> void register(
            Supplier<EntityType<T>> type,
            Supplier<AttributeSupplier.Builder> attributes) {
        PENDING.add(new Pending(type, attributes));
    }

    public static void registerEvents(IEventBus modEventBus) {
        modEventBus.addListener(EntityAttributeRegistry::onAttributeCreation);
    }

    private static void onAttributeCreation(EntityAttributeCreationEvent event) {
        for (Pending pending : PENDING) {
            pending.apply(event);
        }
        PENDING.clear();
    }

    private record Pending(
            Supplier<? extends EntityType<?>> type,
            Supplier<AttributeSupplier.Builder> attributes
    ) {
        @SuppressWarnings("unchecked")
        void apply(EntityAttributeCreationEvent event) {
            event.put((EntityType<? extends LivingEntity>) type.get(), attributes.get().build());
        }
    }
    //? } else {
    /*public static <T extends LivingEntity> void register(
            Supplier<EntityType<T>> type,
            Supplier<AttributeSupplier.Builder> attributes) {
        FabricDefaultAttributeRegistry.register(type.get(), attributes.get());
    }
    *///? }
}
