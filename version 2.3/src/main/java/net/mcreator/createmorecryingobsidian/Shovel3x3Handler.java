package net.mcreator.createmorecryingobsidian;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = "create_more_crying_obsidian")
public class Shovel3x3Handler {

    // ZKONTROLUJ: registry name lopaty z MCreatoru (malými písmeny)
    private static final ResourceLocation TOOL_ID =
            ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "obsidian_coated_netherite_shovel");

    // ZKONTROLUJ: název custom data tagu s nabitím u lopaty
    private static final String USES_TAG = "shovel_uses";

    private static boolean breaking = false; // ochrana proti rekurzi

    private static boolean isOurTool(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(TOOL_ID);
    }

    private static double getUses(ItemStack tool) {
        return tool.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble(USES_TAG);
    }

    private static void setUses(ItemStack tool, double value) {
        CustomData.update(DataComponents.CUSTOM_DATA, tool, tag -> tag.putDouble(USES_TAG, value));
    }

    // Podmínky zapnutí 3x3: nekrčení, Obsidian_coated_abilities == false, nabití > 0
    private static boolean isActive(Player player, ItemStack tool) {
        if (!isOurTool(tool)) return false;
        if (player.isShiftKeyDown()) return false;
        if (player.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities) return false;
        return getUses(tool) > 0;
    }

    private static Direction getFace(Player player) {
        HitResult hit = player.pick(player.blockInteractionRange(), 1.0F, false);
        if (hit instanceof BlockHitResult bhr && hit.getType() == HitResult.Type.BLOCK) {
            return bhr.getDirection();
        }
        return null;
    }

    private static List<BlockPos> getArea(BlockPos c, Direction face) {
        List<BlockPos> list = new ArrayList<>();
        for (int a = -1; a <= 1; a++) {
            for (int b = -1; b <= 1; b++) {
                switch (face.getAxis()) {
                    case Y -> list.add(c.offset(a, 0, b));
                    case X -> list.add(c.offset(0, a, b));
                    case Z -> list.add(c.offset(a, b, 0));
                }
            }
        }
        return list;
    }

    // blok, který se těží lopatou (vynechá bedrock a instamine)
    private static boolean isValid(Level level, BlockPos pos, BlockState state) {
        return !state.isAir()
                && state.is(BlockTags.MINEABLE_WITH_SHOVEL)
                && state.getDestroySpeed(level, pos) > 0;
    }

    private static float speedOf(ItemStack tool, BlockState state, float efficiencyBonus) {
        float base = tool.getDestroySpeed(state);
        return base > 1.0F ? base + efficiencyBonus : base;
    }

    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        ItemStack tool = player.getMainHandItem();
        Level level = player.level();
        if (!isActive(player, tool)) return;

        Optional<BlockPos> posOpt = event.getPosition();
        if (posOpt.isEmpty()) return;

        BlockPos center = posOpt.get();
        BlockState centerState = event.getState();
        if (!isValid(level, center, centerState)) return; // cíl není blok pro lopatu = normální kopání

        Direction face = getFace(player);
        if (face == null) return;

        float hardnessC = centerState.getDestroySpeed(level, center);
        float eff = (float) player.getAttributeValue(Attributes.MINING_EFFICIENCY);
        float speedC = speedOf(tool, centerState, eff);
        if (speedC <= 0) return;

        // čas těžení ~ tvrdost / rychlost; hledáme blok s nejdelším časem
        float tCenter = hardnessC / speedC;
        float tMax = tCenter;
        for (BlockPos pos : getArea(center, face)) {
            BlockState state = level.getBlockState(pos);
            if (!isValid(level, pos, state)) continue;
            float s = speedOf(tool, state, eff);
            if (s <= 0) continue;
            float t = state.getDestroySpeed(level, pos) / s;
            if (t > tMax) tMax = t;
        }

        if (tMax > tCenter) {
            event.setNewSpeed(event.getNewSpeed() * (tCenter / tMax));
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (breaking) return;
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;

        Level level = player.level();
        ItemStack tool = player.getMainHandItem();
        if (!isActive(player, tool)) return;
        if (!isValid(level, event.getPos(), event.getState())) return;

        Direction face = getFace(player);
        if (face == null) return;

        breaking = true;
        try {
            boolean brokeExtra = false;
            for (BlockPos pos : getArea(event.getPos(), face)) {
                if (pos.equals(event.getPos())) continue;
                BlockState state = level.getBlockState(pos);
                if (!isValid(level, pos, state)) continue;
                if (player.gameMode.destroyBlock(pos)) brokeExtra = true;
            }
            // 1 nabití za celé 3x3 rozbití, vždy (bez šance na ušetření)
            if (brokeExtra) {
                setUses(tool, Math.max(0, getUses(tool) - 1));
            }
        } finally {
            breaking = false;
        }
    }
}