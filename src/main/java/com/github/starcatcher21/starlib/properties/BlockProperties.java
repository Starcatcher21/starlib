package com.github.starcatcher21.starlib.properties;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.ToIntFunction;

/** A version-independent builder for commonly used block properties. */
public final class BlockProperties {
    private final BlockBehaviour.Properties properties;

    private BlockProperties(BlockBehaviour.Properties properties) {
        this.properties = properties;
    }

    public static BlockProperties of() {
        return new BlockProperties(BlockBehaviour.Properties.of());
    }

    public static BlockProperties copyOf(BlockBehaviour block) {
        return new BlockProperties(BlockBehaviour.Properties.ofFullCopy(block));
    }

    public BlockProperties mapColor(MapColor color) {
        properties.mapColor(color);
        return this;
    }

    public BlockProperties noCollision() {
        //? if >= 26.1 {
        properties.noCollision();
        //? } else {
        /*properties.noCollission();
        *///? }
        return this;
    }

    public BlockProperties noOcclusion() {
        properties.noOcclusion();
        return this;
    }

    public BlockProperties strength(float strength) {
        properties.strength(strength);
        return this;
    }

    public BlockProperties strength(float hardness, float resistance) {
        properties.strength(hardness, resistance);
        return this;
    }

    public BlockProperties destroyTime(float hardness) {
        properties.destroyTime(hardness);
        return this;
    }

    public BlockProperties explosionResistance(float resistance) {
        properties.explosionResistance(resistance);
        return this;
    }

    public BlockProperties requiresCorrectToolForDrops() {
        properties.requiresCorrectToolForDrops();
        return this;
    }

    public BlockProperties lightLevel(ToIntFunction<BlockState> lightLevel) {
        properties.lightLevel(lightLevel);
        return this;
    }

    public BlockProperties friction(float friction) {
        properties.friction(friction);
        return this;
    }

    public BlockProperties speedFactor(float speedFactor) {
        properties.speedFactor(speedFactor);
        return this;
    }

    public BlockProperties jumpFactor(float jumpFactor) {
        properties.jumpFactor(jumpFactor);
        return this;
    }

    public BlockProperties randomTicks() {
        properties.randomTicks();
        return this;
    }

    public BlockProperties dynamicShape() {
        properties.dynamicShape();
        return this;
    }

    public BlockProperties noLootTable() {
        properties.noLootTable();
        return this;
    }

    public BlockProperties ignitedByLava() {
        properties.ignitedByLava();
        return this;
    }

    public BlockProperties pushReaction(PushReaction reaction) {
        properties.pushReaction(reaction);
        return this;
    }

    public BlockProperties replaceable() {
        properties.replaceable();
        return this;
    }

    /** Returns the mutable Minecraft properties for registration or further configuration. */
    public BlockBehaviour.Properties build() {
        return properties;
    }
}
