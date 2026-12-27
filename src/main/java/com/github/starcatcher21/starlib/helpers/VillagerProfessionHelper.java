package com.github.starcatcher21.starlib.helpers;

import com.github.starcatcher21.starlib.registries.RegistryEntry;
import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.village.poi.PoiType;
//? if >= 26.1 {
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;
//? } else {
/*import net.minecraft.world.entity.npc.VillagerProfession;
*///? }
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Predicate;

public final class VillagerProfessionHelper {

    private VillagerProfessionHelper() {}


    public static VillagerProfession create(
            Component name,
            String nameString,
            RegistryEntry<PoiType> heldJobSite,
            RegistryEntry<PoiType> acquirableJobSite,
            SoundEvent workSound,
            //? if >= 26.1 {
            Int2ObjectMap<ResourceKey<TradeSet>> tradeSetsByLevel
            //? } else {
            /*Int2ObjectMap<ResourceKey<?>> tradeSetsByLevel
            *///? }
    ) {
        //? if >= 26.1 {
        return new VillagerProfession(
                name,
                holder -> holder.is(heldJobSite.getHolder(BuiltInRegistries.POINT_OF_INTEREST_TYPE)),
                holder -> holder.is(acquirableJobSite.getHolder(BuiltInRegistries.POINT_OF_INTEREST_TYPE)),
                ImmutableSet.<Item>of(),
                ImmutableSet.<Block>of(),
                workSound,
                tradeSetsByLevel
        );
        //? } else {
        /*return new VillagerProfession(
                nameString,
                holder -> holder.is(heldJobSite.getHolder(BuiltInRegistries.POINT_OF_INTEREST_TYPE)),
                holder -> holder.is(acquirableJobSite.getHolder(BuiltInRegistries.POINT_OF_INTEREST_TYPE)),
                ImmutableSet.<Item>of(),
                ImmutableSet.<Block>of(),
                workSound
        );
        *///? }
    }
}
