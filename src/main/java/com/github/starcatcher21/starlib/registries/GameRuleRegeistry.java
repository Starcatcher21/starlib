package com.github.starcatcher21.starlib.registries;

//? if >= 26.4 {
/*import net.minecraft.commands.arguments.SerializableArgument;
 *///? }
//? if >= 26.1 {
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
//? } else {
/*import net.minecraft.resources.Identifier;
import net.minecraft.world.level.GameRules;
*///? }

public record GameRuleRegeistry(
        String modId,
        Registration<?> registration
) {

    //? if < 26.1 {
    /*public GameRuleRegeistry(String modId) {
        this(modId, null);
    }
    *///? }

    /** Version-agnostic category; maps to each version's vanilla category type. */
    public enum RuleCategory {
        PLAYER, MOBS, SPAWNING, DROPS, UPDATES, CHAT, MISC;

        //? if >= 26.1 {
        GameRuleCategory vanilla() {
            return switch (this) {
                case PLAYER   -> GameRuleCategory.PLAYER;
                case MOBS     -> GameRuleCategory.MOBS;
                case SPAWNING -> GameRuleCategory.SPAWNING;
                case DROPS    -> GameRuleCategory.DROPS;
                case UPDATES  -> GameRuleCategory.UPDATES;
                case CHAT     -> GameRuleCategory.CHAT;
                case MISC     -> GameRuleCategory.MISC;
            };
        }
        //? } else {
        /*GameRules.Category vanilla() {
            return GameRules.Category.valueOf(this.name());
        }
        *///? }
    }

    //? if >= 26.1 {
    public RegistryEntry<?> register(String name, boolean defaultValue, RuleCategory category) {
        GameRule<Boolean> gamerule = new GameRule<Boolean>(
                category.vanilla(),
                GameRuleType.BOOL,
                //? if >= 26.4 {
                /*(SerializableArgument.ContextFree<Boolean>)
                *///? }
                BoolArgumentType.bool(),
                GameRuleTypeVisitor::visitBoolean,
                Codec.BOOL,
                (Boolean b) -> b ? 1 : 0,
                defaultValue,
                FeatureFlagSet.of()
        );

        @SuppressWarnings("unchecked")
        Registration<GameRule<?>> reg = (Registration<GameRule<?>>) (Registration<?>) registration;
        return reg.register(name, () -> gamerule);
    }
    //? } else {
    /*public RegistryEntry<?> register(String name, boolean defaultValue, RuleCategory category) {
        GameRules.Key<GameRules.BooleanValue> key = GameRules.register(
                modId + ":" + name,
                category.vanilla(),
                GameRules.BooleanValue.create(defaultValue)
        );
        return RegistryEntry.of(Identifier.fromNamespaceAndPath(this.modId, name), key);
    }
    *///? }
}
