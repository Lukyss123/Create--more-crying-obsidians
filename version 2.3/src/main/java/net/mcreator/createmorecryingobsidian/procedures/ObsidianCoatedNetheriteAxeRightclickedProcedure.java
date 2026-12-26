package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModEntities;

public class ObsidianCoatedNetheriteAxeRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double damage = 0;
		String color = "";
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			if (!(entity instanceof Player _plrCldCheck1 && _plrCldCheck1.getCooldowns().isOnCooldown(itemstack.getItem()))) {
				if (!(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN))) {
					if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses") == 0) {
						if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler5
								? _modHandler5.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
							if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
								ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()).copy();
								_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler7
										? _modHandler7.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() - 1);
								_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
							}
							{
								final String _tagName = "axe_uses";
								final double _tagValue = 1;
								CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
							}
						} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler12
								? _modHandler12.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
							if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
								ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()).copy();
								_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler14
										? _modHandler14.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() - 1);
								_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
							}
							{
								final String _tagName = "axe_uses";
								final double _tagValue = 10;
								CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
							}
						}
					}
					if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses") >= 1) {
						if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("chabcount") >= 1) {
							if (entity instanceof LivingEntity _livEnt23 && _livEnt23.hasEffect(MobEffects.DAMAGE_BOOST) && !(entity instanceof LivingEntity _livEnt24 && _livEnt24.hasEffect(MobEffects.WEAKNESS))) {
								damage = 10 + 2.5 * (1 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.DAMAGE_BOOST) ? _livEnt.getEffect(MobEffects.DAMAGE_BOOST).getAmplifier() : 0));
							} else if (entity instanceof LivingEntity _livEnt26 && _livEnt26.hasEffect(MobEffects.WEAKNESS) && !(entity instanceof LivingEntity _livEnt27 && _livEnt27.hasEffect(MobEffects.DAMAGE_BOOST))) {
								damage = 10 - 2 * (1 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.WEAKNESS) ? _livEnt.getEffect(MobEffects.WEAKNESS).getAmplifier() : 0));
							} else if (entity instanceof LivingEntity _livEnt29 && _livEnt29.hasEffect(MobEffects.DAMAGE_BOOST) && entity instanceof LivingEntity _livEnt30 && _livEnt30.hasEffect(MobEffects.WEAKNESS)) {
								damage = (10 + 2.5 * (1 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.DAMAGE_BOOST) ? _livEnt.getEffect(MobEffects.DAMAGE_BOOST).getAmplifier() : 0)))
										- 2 * (1 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.WEAKNESS) ? _livEnt.getEffect(MobEffects.WEAKNESS).getAmplifier() : 0));
							} else {
								damage = 10;
							}
							{
								final String _tagName = "axe_uses";
								final double _tagValue = (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses") - 1);
								CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
							}
							if (entity instanceof Player _player)
								_player.getCooldowns().addCooldown(itemstack.getItem(), 10);
							{
								final String _tagName = "chabcount";
								final double _tagValue = (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("chabcount") - 1);
								CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
							}
							if (world instanceof ServerLevel _level) {
								Entity entityToSpawn = CreateMoreCryingObsidianModEntities.COATED_AXE_ENTITY.get().spawn(_level, BlockPos.containing(x, y + 1, z), MobSpawnType.MOB_SUMMONED);
								if (entityToSpawn != null) {
									entityToSpawn.setYRot(entity.getYRot() + 30);
									entityToSpawn.setYBodyRot(entity.getYRot() + 30);
									entityToSpawn.setYHeadRot(entity.getYRot() + 30);
								}
							}
							for (Entity entityiterator : world.getEntities(entity, new AABB((x + 4), y, (z + 4), (x - 4), (y + 1.5), (z - 4)))) {
								if (!(entityiterator instanceof TamableAnimal _tamIsTamedBy && entity instanceof LivingEntity _livEnt ? _tamIsTamedBy.isOwnedBy(_livEnt) : false)) {
									if (3.4 >= (new Vec3((entityiterator.getX()), 0, (entityiterator.getZ()))).distanceTo((new Vec3((entity.getX()), 0, (entity.getZ())))) && entity instanceof LivingEntity _livAtk
											&& (world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F), entityiterator.getBoundingBox().getCenter(), net.minecraft.world.level.ClipContext.Block.COLLIDER,
													net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS
													|| world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F),
															new net.minecraft.world.phys.Vec3(entityiterator.getBoundingBox().minX + 0.0625, entityiterator.getBoundingBox().minY + 0.0625, entityiterator.getBoundingBox().minZ + 0.0625),
															net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS
													|| world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F),
															new net.minecraft.world.phys.Vec3(entityiterator.getBoundingBox().maxX - 0.0625, entityiterator.getBoundingBox().minY + 0.0625, entityiterator.getBoundingBox().minZ + 0.0625),
															net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS
													|| world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F),
															new net.minecraft.world.phys.Vec3(entityiterator.getBoundingBox().minX + 0.0625, entityiterator.getBoundingBox().minY + 0.0625, entityiterator.getBoundingBox().maxZ - 0.0625),
															net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS
													|| world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F),
															new net.minecraft.world.phys.Vec3(entityiterator.getBoundingBox().maxX - 0.0625, entityiterator.getBoundingBox().minY + 0.0625, entityiterator.getBoundingBox().maxZ - 0.0625),
															net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS
													|| world.clip(new net.minecraft.world.level.ClipContext(_livAtk.getEyePosition(1.0F),
															new net.minecraft.world.phys.Vec3(entityiterator.getBoundingBox().maxX - 0.0625, entityiterator.getBoundingBox().maxY - 0.0625, entityiterator.getBoundingBox().maxZ - 0.0625),
															net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, _livAtk)).getType() == net.minecraft.world.phys.HitResult.Type.MISS)) {
										if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER)
												? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER).getAmplifier()
												: 0) == 2) {
											entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.PLAYER_ATTACK), entity), (float) (damage - 4));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.STUN, 60, 0));
											if (entityiterator instanceof LivingEntity _entity)
												_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER);
										} else if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER)
												? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER).getAmplifier()
												: 0) == 1) {
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1));
											entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.PLAYER_ATTACK), entity), (float) (damage - 2));
										} else if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER)
												? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER).getAmplifier()
												: 0) == 0) {
											entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.PLAYER_ATTACK), entity), (float) damage);
										}
										if (!(entityiterator instanceof LivingEntity _livEnt65 && _livEnt65.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN))) {
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER, 30,
														(entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER)
																? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.STUN_COUNTER).getAmplifier()
																: 0) + 1,
														false, false));
										}
									}
								}
							}
							if (false == entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities) {
								if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("chabcount") == 1) {
									color = "\u00A7c";
								} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("chabcount") == 2) {
									color = "\u00A76";
								} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("chabcount") == 3) {
									color = "\u00A72";
								} else {
									color = "";
								}
								if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
									if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler75
											? _modHandler75.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal((color + ""
													+ ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses")) + ""
															+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler79
																	? _modHandler79.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
																	: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses"))))))),
													true);
									} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler84
											? _modHandler84.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
										if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses")) {
											if (entity instanceof Player _player && !_player.level().isClientSide())
												_player.displayClientMessage(Component.literal((color + ""
														+ ("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler88
																? _modHandler88.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
																: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses")))))),
														true);
										} else {
											if (entity instanceof Player _player && !_player.level().isClientSide())
												_player.displayClientMessage(Component.literal((color + ""
														+ ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses")) + ""
																+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler95
																		? _modHandler95.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
																		: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses"))))))),
														true);
										}
									} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler100
											? _modHandler100.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
											|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler102
													? _modHandler102.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
													: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(
													Component.literal((color + "" + ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("axe_uses")) + " / 0")))), true);
									}
								}
							}
						}
					}
				}
			}
		}
	}
}