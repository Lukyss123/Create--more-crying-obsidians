package net.mcreator.createmorecryingobsidian.potion;

import net.neoforged.neoforge.common.NeoForgeMod;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class WitheringStage3MobEffect extends MobEffect {
	public WitheringStage3MobEffect() {
		super(MobEffectCategory.HARMFUL, -12639189);
		this.addAttributeModifier(Attributes.STEP_HEIGHT, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_0"), 0.75, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.JUMP_STRENGTH, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_1"), -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.MOVEMENT_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_2"), -0.4, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.MINING_EFFICIENCY, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_3"), -0.6, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.SUBMERGED_MINING_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_4"), -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(NeoForgeMod.SWIM_SPEED, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_5"), -0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_6"), -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.ENTITY_INTERACTION_RANGE, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_7"), -0.4, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(Attributes.MAX_HEALTH, ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "effect.withering_stage_3_8"), -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	}
}