package com.github.starcatcher21.starlib.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

//? if neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
*///? }

/** A registry owned by one mod. Call register() on Fabric or attach it to the mod event bus on NeoForge. */
public final class Registration<T> {
    private final String modId;
    //? if neoforge {
    /*private final DeferredRegister<T> deferred;
    *///? } else {
    private final Registry<T> registry;
    private final List<Runnable> pending = new ArrayList<>();
    private boolean registered;
    //? }

    public Registration(String modId, Registry<T> registry) {
        this.modId = modId;
        //? if neoforge {
        /*this.deferred = DeferredRegister.create(registry.key(), modId);
        *///? } else {
        this.registry = registry;
        //? }
    }

    public <I extends T> RegistryEntry<I> register(String path, Supplier<? extends I> factory) {
        Identifier id = Identifier.fromNamespaceAndPath(modId, path);
        //? if neoforge {
        /*var entry = deferred.register(path, factory);
        return new RegistryEntry<>(id, entry);
        *///? } else {
        if (registered) throw new IllegalStateException("Registry already registered");
        Pending<I> entry = new Pending<>();
        pending.add(() -> entry.value = Registry.register(registry, id, factory.get()));
        return new RegistryEntry<>(id, entry);
        //? }
    }

    //? if neoforge {
    /*public void register(IEventBus modEventBus) {
        deferred.register(modEventBus);
    }
    *///? } else {
    public void register() {
        if (registered) throw new IllegalStateException("Registry already registered");
        registered = true;
        pending.forEach(Runnable::run);
        pending.clear();
    }

    private static final class Pending<I> implements Supplier<I> {
        private I value;

        @Override
        public I get() {
            if (value == null) throw new IllegalStateException("Registry entry is not registered yet");
            return value;
        }
    }
    //? }
}
