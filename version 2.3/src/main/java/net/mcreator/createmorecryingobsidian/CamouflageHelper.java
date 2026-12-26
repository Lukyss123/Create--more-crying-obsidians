package net.mcreator.createmorecryingobsidian.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CamouflageHelper {

    public static ItemInteractionResult use(Block self, ItemStack stack, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND || hit.getDirection() != Direction.UP || player.isShiftKeyDown())
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        BlockEntity be = level.getBlockEntity(pos);
        if (!(be instanceof CamoKineticBlockEntity camo))
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        ItemStack stored = camo.getCamouflage();
        boolean isWrench = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString().equals("create:wrench");

        if (!stored.isEmpty()) {
            // Wrench: sundá texturu a vrátí blok
            if (isWrench) {
                if (!level.isClientSide) {
                    ItemStack back = stored.copy();
                    camo.setCamouflage(ItemStack.EMPTY);
                    if (!player.getInventory().add(back))
                        player.drop(back, false);
                }
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
            // Stejný blok v ruce: přepne stranu textury
            if (ItemStack.isSameItem(stack, stored)) {
                if (!level.isClientSide)
                    camo.rotateCamouflage();
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!camo.canBeCamouflaged())
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() != self) {
            if (!level.isClientSide) {
                camo.setCamouflage(stack);
                if (!player.getAbilities().instabuild)
                    stack.shrink(1);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public static void dropOnRemove(BlockState state, BlockState newState, Level level, BlockPos pos) {
        if (state.is(newState.getBlock()) || level.isClientSide)
            return;

        BlockEntity be = level.getBlockEntity(pos);
        if (!(be instanceof CamoKineticBlockEntity camo))
            return;

        // Nahrazeno jiným blokem s camouflage: data se přenesou do nového block entity
        boolean carryOver = newState.getBlock() instanceof EntityBlock eb
            && eb.newBlockEntity(pos, newState) instanceof CamoKineticBlockEntity;
        if (carryOver) {
            CamoKineticBlockEntity.stash(level, pos, camo);
            return;
        }

        // Jinak (rozbito, vzduch...) blok vypadne
        if (!camo.getCamouflage().isEmpty())
            Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, camo.getCamouflage().copy());
    }
}