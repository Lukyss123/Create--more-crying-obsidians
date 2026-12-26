package net.mcreator.createmorecryingobsidian.custom;

import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import com.simibubi.create.foundation.utility.CreateLang;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.content.kinetics.base.IRotate.StressImpact;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import static net.minecraft.ChatFormatting.GRAY;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansFlyingConfiguration;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

@EventBusSubscriber(value = Dist.CLIENT, modid = "create_more_crying_obsidian")
public class ItemTooltips {

	private static final DecimalFormat SU_FORMAT;
	static {
		DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ROOT);
		symbols.setGroupingSeparator(',');
		SU_FORMAT = new DecimalFormat("#,###", symbols);
	}

	@SubscribeEvent
	public static void onTooltip(ItemTooltipEvent event) {
		net.minecraft.world.item.Item item = event.getItemStack().getItem();
		net.minecraft.world.level.block.Block block = net.minecraft.world.level.block.Block.byItem(item);
		if (block == null)
			return;

		double su = Stresimpactreinforced.getImpactPerRpm(block);
		if (su < 0)
			return;

		CreateLang.translate("tooltip.stressImpact").style(GRAY).addTo(event.getToolTip());

		int tier = su >= 8 ? 2 : su >= 2 ? 1 : 0;
		StressImpact impact = tier == 2 ? StressImpact.HIGH : tier == 1 ? StressImpact.MEDIUM : StressImpact.LOW;

		String suFormatted = SU_FORMAT.format((int) su);

		CreateLang.builder()
			.add(CreateLang.text(TooltipHelper.makeProgressBar(3, tier + 1)).style(impact.getAbsoluteColor()))
			.add(CreateLang.text(suFormatted + "x "))
			.translate("generic.unit.rpm")
			.addTo(event.getToolTip());
	
		if (event.getItemStack().is(CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get().asItem())
   			&& !CreateMoreCryingObsidiansFlyingConfiguration.ALLOW_REINFORCED_COLORFUL_CRYING_OBSIDIAN.get()) {
    	event.getToolTip().add(Component.translatable("item.create_more_crying_obsidian.reinforced_colorful_obsidian_allow"));
		}
	}
}