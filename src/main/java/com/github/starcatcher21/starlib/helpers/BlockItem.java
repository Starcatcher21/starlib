package com.github.starcatcher21.starlib.helpers;

import java.util.Map;
import java.util.function.Supplier;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
//? if < 26.4 {
/*import net.minecraft.world.level.block.SoundType;
*///? } else {
//? }
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
//? if >= 26.2 {
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import org.jspecify.annotations.Nullable;
//? } else if >= 26.1 {
/*import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.advancements.CriteriaTriggers;
import org.jspecify.annotations.Nullable;
*///? } else {
/*import net.minecraft.advancements.CriteriaTriggers;
import javax.annotation.Nullable;
*///? }
import net.minecraft.world.phys.shapes.CollisionContext;

public class BlockItem extends Item {
    private final Supplier<Block> blockSupplier;

    // Primary constructor accepting a Supplier / RegistrySupplier
    public BlockItem(final Supplier<Block> blockSupplier, final Properties properties) {
        super(properties);
        this.blockSupplier = blockSupplier;
    }

    // Convenience overload for raw Block instances
    public BlockItem(final Block block, final Properties properties) {
        this(() -> block, properties);
    }

    public InteractionResult useOn(final UseOnContext context) {
        InteractionResult placeResult = this.place(new BlockPlaceContext(context));
        //? if >= 26.1 {
        return !placeResult.consumesAction() && context.getItemInHand().has(DataComponents.CONSUMABLE) ? super.use(context.getLevel(), context.getPlayer(), context.getHand()) : placeResult;
        //? } else {
        /*if (!placeResult.consumesAction() && context.getItemInHand().has(DataComponents.FOOD)) {
            InteractionResult interactionresult1 = super.use(context.getLevel(), context.getPlayer(), context.getHand()).getResult();
            return interactionresult1 == InteractionResult.CONSUME ? InteractionResult.CONSUME_PARTIAL : interactionresult1;
        } else {
            return placeResult;
        }
        *///? }
    }

    public InteractionResult place(final BlockPlaceContext placeContext) {
        if (!this.getBlock().isEnabled(placeContext.getLevel().enabledFeatures())) {
            return InteractionResult.FAIL;
        } else if (!placeContext.canPlace()) {
            return InteractionResult.FAIL;
        } else {
            BlockPlaceContext updatedPlaceContext = this.updatePlacementContext(placeContext);
            if (updatedPlaceContext == null) {
                return InteractionResult.FAIL;
            } else {
                BlockState placementState = this.getPlacementState(updatedPlaceContext);
                if (placementState == null) {
                    return InteractionResult.FAIL;
                } else if (!this.placeBlock(updatedPlaceContext, placementState)) {
                    return InteractionResult.FAIL;
                } else {
                    BlockPos pos = updatedPlaceContext.getClickedPos();
                    Level level = updatedPlaceContext.getLevel();
                    Player player = updatedPlaceContext.getPlayer();
                    ItemStack itemStack = updatedPlaceContext.getItemInHand();
                    BlockState placedState = level.getBlockState(pos);
                    if (placedState.is(placementState.getBlock())) {
                        placedState = this.updateBlockStateFromTag(pos, level, itemStack, placedState);
                        this.updateCustomBlockEntityTag(pos, level, player, itemStack, placedState);
                        updateBlockEntityComponents(level, pos, itemStack);
                        placedState.getBlock().setPlacedBy(level, pos, placedState, player, itemStack);
                        if (player instanceof ServerPlayer) {
                            ServerPlayer serverPlayer = (ServerPlayer)player;
                            CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, pos, itemStack);
                        }
                    }

                    //? if < 26.4 {
                    /*SoundType soundType = placedState.getSoundType();
                    *///? } else {
                    var soundType = placedState.getSounds(level, pos, player);
                    //? }
                    level.playSound(player, pos, this.getPlaceSound(placedState), SoundSource.BLOCKS, (
                            //? if < 26.4 {
                            /*soundType.getVolume()
                            *///? } else {
                            soundType.volume()
                            //? }
                                    + 1.0F) / 2.0F,
                            //? if < 26.4 {
                            /*soundType.getPitch()
                            *///? } else {
                            soundType.pitch()
                            //? }
                                    * 0.8F);
                    level.gameEvent(GameEvent.BLOCK_PLACE, pos, Context.of(player, placedState));
                    itemStack.consume(1, player);
                    return InteractionResult.SUCCESS;
                }
            }
        }
    }

    protected SoundEvent getPlaceSound(final BlockState blockState) {
        //? if < 26.4 {
        /*return blockState.getSoundType().getPlaceSound();
        *///? } else {
        return null;
        //? }
    }

    public @Nullable BlockPlaceContext updatePlacementContext(final BlockPlaceContext context) {
        return context;
    }

    private static void updateBlockEntityComponents(final Level level, final BlockPos pos, final ItemStack itemStack) {
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity != null) {
            entity.applyComponentsFromItemStack(itemStack);
            entity.setChanged();
        }
    }

    protected boolean updateCustomBlockEntityTag(final BlockPos pos, final Level level, final @Nullable Player player, final ItemStack itemStack, final BlockState placedState) {
        return updateCustomBlockEntityTag(level, player, pos, itemStack);
    }

    protected @Nullable BlockState getPlacementState(final BlockPlaceContext context) {
        BlockState stateForPlacement = this.getBlock().getStateForPlacement(context);
        return stateForPlacement != null && this.canPlace(context, stateForPlacement) ? stateForPlacement : null;
    }

    private BlockState updateBlockStateFromTag(final BlockPos pos, final Level level, final ItemStack itemStack, final BlockState placedState) {
        BlockItemStateProperties blockState = (BlockItemStateProperties)itemStack.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY);
        if (blockState.isEmpty()) {
            return placedState;
        } else {
            BlockState modifiedState = blockState.apply(placedState);
            if (modifiedState != placedState) {
                level.setBlock(pos, modifiedState, 2);
            }

            return modifiedState;
        }
    }

    protected boolean canPlace(final BlockPlaceContext context, final BlockState stateForPlacement) {
        Player player = context.getPlayer();
        //? if >= 26.1 {
        return (!this.mustSurvive() || stateForPlacement.canSurvive(context.getLevel(), context.getClickedPos())) && context.getLevel().isUnobstructed(stateForPlacement, context.getClickedPos(), CollisionContext.placementContext(player));
        //? } else {
        /*CollisionContext collisioncontext = player == null ? CollisionContext.empty() : CollisionContext.of(player);
        return (!this.mustSurvive() || stateForPlacement.canSurvive(context.getLevel(), context.getClickedPos())) && context.getLevel().isUnobstructed(stateForPlacement, context.getClickedPos(), collisioncontext);
        *///? }
    }

    protected boolean mustSurvive() {
        return true;
    }

    protected boolean placeBlock(final BlockPlaceContext context, final BlockState placementState) {
        return context.getLevel().setBlock(context.getClickedPos(), placementState, 11);
    }

    public static boolean updateCustomBlockEntityTag(final Level level, final @Nullable Player player, final BlockPos pos, final ItemStack itemStack) {
        //? if >= 26.1 {
        if (level.isClientSide()) {
            return false;
        } else {
            TypedEntityData<BlockEntityType<?>> customData = (TypedEntityData) itemStack.get(DataComponents.BLOCK_ENTITY_DATA);
            if (customData != null) {
                BlockEntity blockEntity = level.getBlockEntity(pos);
                if (blockEntity != null) {
                    BlockEntityType<?> type = blockEntity.getType();
                    if (type != customData.type()) {
                        return false;
                    }

                    if (!type.onlyOpCanSetNbt() || player != null && player.canUseGameMasterBlocks()) {
                        return customData.loadInto(blockEntity, level.registryAccess());
                    }

                    return false;
                }
            }

            return false;
        }
        //? } else {
        /*BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity != null) {
            blockentity.applyComponentsFromItemStack(itemStack);
            blockentity.setChanged();
            return true;
        }
        return false;
        *///? }
    }

    //? if >= 26.1 {
    public boolean shouldPrintOpWarning(final ItemStack stack, final @Nullable Player player) {
        if (player != null && player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER)) {
            TypedEntityData<BlockEntityType<?>> blockEntityData = (TypedEntityData)stack.get(DataComponents.BLOCK_ENTITY_DATA);
            if (blockEntityData != null) {
                return ((BlockEntityType)blockEntityData.type()).onlyOpCanSetNbt();
            }
        }

        return false;
    }
    //? }

    public Block getBlock() {
        return this.blockSupplier.get();
    }

    public void registerBlocks(final Map<Block, Item> map, final Item item) {
        map.put(this.getBlock(), item);
    }

    public boolean canFitInsideContainerItems() {
        return !(this.getBlock() instanceof ShulkerBoxBlock);
    }

    public void onDestroyed(final ItemEntity entity) {
        ItemContainerContents container = (ItemContainerContents)entity.getItem().set(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        if (container != null) {
            //? if >= 26.1 {
            ItemUtils.onContainerDestroyed(entity, container.nonEmptyItemCopyStream());
            //? } else {
            /*ItemUtils.onContainerDestroyed(entity, container.nonEmptyItemsCopy());
            *///? }
        }
    }

    //? if >= 26.1 {
    public static void setBlockEntityData(final ItemStack stack, final BlockEntityType<?> type, final TagValueOutput output) {
        output.discard("id");
        if (output.isEmpty()) {
            stack.remove(DataComponents.BLOCK_ENTITY_DATA);
        } else {
            BlockEntity.addEntityType(output, type);
            stack.set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(type, output.buildResult()));
        }
    }
    //? } else {
    /*public static void setBlockEntityData(ItemStack itemStack, BlockEntityType<?> type, CompoundTag compoundTag) {
        compoundTag.remove("id");
        if (compoundTag.isEmpty()) {
            itemStack.remove(DataComponents.BLOCK_ENTITY_DATA);
        } else {
            BlockEntity.addEntityType(compoundTag, type);
            itemStack.set(DataComponents.BLOCK_ENTITY_DATA, CustomData.of(compoundTag));
        }

    }
    *///? }
}
