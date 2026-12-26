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

import net.mcreator.createmorecryingobsidian.world.inventory.ObsidianActivatorGuipage3Menu;
import net.mcreator.createmorecryingobsidian.network.ObsidianActivatorGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ObsidianActivatorGuipage3Screen extends AbstractContainerScreen<ObsidianActivatorGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_activator_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/other_gui.png");

	public ObsidianActivatorGuipage3Screen(ObsidianActivatorGuipage3Menu container, Inventory inventory, Component text) {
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_activator_guipage_3.label_obsidian_activator"), 43, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_activator_guipage_3.label_obsidian_activator_is_used_for"), 8, 59, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_activator_guipage_3.label_activating_reinforced_obsidians"), 8, 69, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_activator_guipage_3.label_rightclick"), 8, 79, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.obsidian_activator_guipage_3.button_back"), e -> {
			int x = ObsidianActivatorGuipage3Screen.this.x;
			int y = ObsidianActivatorGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ObsidianActivatorGuipage3ButtonMessage(0, x, y, z));
				ObsidianActivatorGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
	}
}