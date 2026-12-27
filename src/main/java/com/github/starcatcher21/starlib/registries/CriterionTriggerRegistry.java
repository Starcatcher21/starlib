package com.github.starcatcher21.starlib.registries;

//? if >= 26.2 {
import net.minecraft.advancements.triggers.CriterionTrigger;
//? } else {
/*import net.minecraft.advancements.CriterionTrigger;
*///? }

public record CriterionTriggerRegistry(String modId, Registration<CriterionTrigger<?>> registration) {

    public <T extends CriterionTrigger<?>> RegistryEntry<T> register(String name, T trigger) {
        return this.registration.register(name, () -> trigger);
    }
}
