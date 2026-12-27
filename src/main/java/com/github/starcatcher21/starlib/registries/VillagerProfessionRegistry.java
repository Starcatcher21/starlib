package com.github.starcatcher21.starlib.registries;

//? if >= 26.1 {
import net.minecraft.world.entity.npc.villager.VillagerProfession;
//? } else {
/*import net.minecraft.world.entity.npc.VillagerProfession;
*///? }

public record VillagerProfessionRegistry(String modId, Registration<VillagerProfession> registration) {
    public RegistryEntry<VillagerProfession> register(String name, VillagerProfession villagerProfession) {
        return this.registration.register(name, () -> villagerProfession);
    }
}
