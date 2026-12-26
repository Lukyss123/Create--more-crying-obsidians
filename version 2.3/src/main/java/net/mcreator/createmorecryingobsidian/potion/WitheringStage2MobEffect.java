package net.mcreator.createmorecryingobsidian.potion;

import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.EffectCure;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

import java.util.Set;

public class WitheringStage2MobEffect extends MobEffect {
	public WitheringStage2MobEffect() {
		super(MobEffectCategory.HARMFUL, -12639189);
		this.addAttributeModifier(Attributes.MOVEMENT_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_0"), -0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.MINING_EFFICIENCY, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_1"), -0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.SUBMERGED_MINING_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_2"), -0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(NeoForgeMod.SWIM_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_3"), -0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_4"), -0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.ENTITY_INTERACTION_RANGE, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_5"), -0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.MAX_HEALTH, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_2_6"), -0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	}

	@Override
	public void fillEffectCures(Set<EffectCure> cures, MobEffectInstance effectInstance) {
		cures.add(EffectCures.MILK);
		cures.add(EffectCures.PROTECTED_BY_TOTEM);
		cures.add(EffectCures.HONEY);
	}
}