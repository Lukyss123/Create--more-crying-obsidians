package net.mcreator.createmorecryingobsidian;

import java.util.IdentityHashMap;
import java.util.Map;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import net.createmod.catnip.lang.FontHelper.Palette;
import com.simibubi.create.foundation.item.ItemDescription;

@EventBusSubscriber(value = Dist.CLIENT)
public class CreateStyleTooltips {

    private static final String MOD_ID = "create_more_crying_obsidian";

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        // Create je u tebe volitelná závislost, bez něj se nic nestane
        if (!ModList.get().isLoaded("create"))
            return;

        Item item = event.getItemStack().getItem();
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        if (!MOD_ID.equals(id.getNamespace()))
            return;

        Impl.apply(item, event);
    }

    // Odděleno, aby se třídy Create načetly až při prvním použití
    private static class Impl {
        private static final Map<Item, ItemDescription.Modifier> MODIFIERS = new IdentityHashMap<>();

        static void apply(Item item, ItemTooltipEvent event) {
            MODIFIERS.computeIfAbsent(item, i -> new ItemDescription.Modifier(i, Palette.STANDARD_CREATE)).modify(event);
        }
    }
}