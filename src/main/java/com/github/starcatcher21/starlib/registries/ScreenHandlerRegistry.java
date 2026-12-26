package com.github.starcatcher21.starlib.registries;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public record ScreenHandlerRegistry(String modid, Registration<MenuType<?>> registration) {

    public <W extends AbstractContainerMenu>RegistryEntry<MenuType<W>> register(String name, MenuType<W> type) {
        return registration.register(name, () -> type);
    }
}
