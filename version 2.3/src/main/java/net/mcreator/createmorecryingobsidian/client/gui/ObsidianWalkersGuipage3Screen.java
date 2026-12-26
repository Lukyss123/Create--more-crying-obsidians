package net.mcreator.createmorecryingobsidian.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.createmorecryingobsidian.world.inventory.ObsidianWalkersGuipage3Menu;
import net.mcreator.createmorecryingobsidian.procedures.BootsShowRequirementProcedure;
import net.mcreator.createmorecryingobsidian.procedures.BootsShowRequirementNotProcedure;
import net.mcreator.createmorecryingobsidian.network.ObsidianWalkersGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ObsidianWalkersGuipage3Screen extends AbstractContainerScreen<ObsidianWalkersGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_walkers_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_walkers_inv.png");

	public ObsidianWalkersGuipage3Screen(ObsidianWalkersGuipage3Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		boolean customTooltipShown = false;
		if (mouseX > leftPos + 69 && mouseX < leftPos + 105 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.tooltip_obsidian_coated_netherite_ingot"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (BootsShowRequirementNotProcedure.execute(entity))
			if (mouseX > leftPos + 57 && mouseX < leftPos + 165 && mouseY > topPos + 119 && mouseY < topPos + 138) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.tooltip_require_advancement_denied_by_t"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (BootsShowRequirementNotProcedure.execute(entity))
			if (mouseX > leftPos + 9 && mouseX < leftPos + 57 && mouseY > topPos + 129 && mouseY < topPos + 138) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.tooltip_require_advancement_denied_by_t1"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (!customTooltipShown)
			this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(IMAGE_0, this.leftPos + 69, this.topPos + 20, 0, 0, 36, 36, 36, 36);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_other"), 45, 6, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_obsidian_walker_let_you_walk_on"), 8, 59, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_lava"), 8, 69, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_when_you_swim_in_lava"), 8, 79, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_be_lounched_up"), 8, 89, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_will_be_lounched_up"), 8, 99, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_fire_resistance_crouch_to_be_lou"), 8, 109, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_they_will_save_you_in_end_void_t"), 8, 119, -12829636, false);
		if (BootsShowRequirementProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_the_end_void_too"), 9, 129, -12829636, false);
		if (BootsShowRequirementNotProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_sskglitchedtexttexttexttexttext"), 9, 129, -12829636, false);
		if (BootsShowRequirementNotProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_sskglitchedtexttexttext"), 58, 119, -12829636, false);
		if (BootsShowRequirementProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.label_they_will_also_save"), 58, 119, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.obsidian_walkers_guipage_3.button_back"), e -> {
			int x = ObsidianWalkersGuipage3Screen.this.x;
			int y = ObsidianWalkersGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ObsidianWalkersGuipage3ButtonMessage(0, x, y, z));
				ObsidianWalkersGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
	}
}