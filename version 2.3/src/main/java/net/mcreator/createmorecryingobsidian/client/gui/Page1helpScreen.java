package net.mcreator.createmorecryingobsidian.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.createmorecryingobsidian.world.inventory.Page1helpMenu;
import net.mcreator.createmorecryingobsidian.network.Page1helpButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class Page1helpScreen extends AbstractContainerScreen<Page1helpMenu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_empty3;
	private Button button_empty4;
	private Button button_empty6;
	private Button button_empty7;
	private Button button_close;
	private Button button_empty;
	private Button button_empty1;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/page_1help.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/coated_tools_gui.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/other_gui.png");
	private static final ResourceLocation IMAGE_2 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/reinforced_colorful_inv.png");

	public Page1helpScreen(Page1helpMenu container, Inventory inventory, Component text) {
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
		if (mouseX > leftPos + 23 && mouseX < leftPos + 59 && mouseY > topPos + 64 && mouseY < topPos + 100) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.page_1help.tooltip_reinforced_crying_obsidians"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 117 && mouseX < leftPos + 153 && mouseY > topPos + 64 && mouseY < topPos + 100) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.page_1help.tooltip_other"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 70 && mouseX < leftPos + 106 && mouseY > topPos + 64 && mouseY < topPos + 100) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.page_1help.tooltip_reinforced_obsidians_calculator"), mouseX, mouseY);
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
		guiGraphics.blit(IMAGE_0, this.leftPos + 23, this.topPos + 64, 0, 0, 36, 36, 36, 36);
		guiGraphics.blit(IMAGE_1, this.leftPos + 117, this.topPos + 64, 0, 0, 36, 36, 36, 36);
		guiGraphics.blit(IMAGE_2, this.leftPos + 70, this.topPos + 64, 0, 0, 36, 36, 36, 36);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.page_1help.label_create_more_crying_obsidians"), 13, 10, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.page_1help.label_guide"), 74, 24, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_empty3 = new PlainTextButton(this.leftPos + 23, this.topPos + 80, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty3"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(0, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty3);
		button_empty4 = new PlainTextButton(this.leftPos + 23, this.topPos + 64, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty4"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(1, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty4);
		button_empty6 = new PlainTextButton(this.leftPos + 117, this.topPos + 80, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty6"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(2, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty6);
		button_empty7 = new PlainTextButton(this.leftPos + 117, this.topPos + 64, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty7"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(3, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty7);
		button_close = Button.builder(Component.translatable("gui.create_more_crying_obsidian.page_1help.button_close"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(4, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 23, this.topPos + 127, 130, 20).build();
		this.addRenderableWidget(button_close);
		button_empty = new PlainTextButton(this.leftPos + 70, this.topPos + 64, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(5, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty);
		button_empty1 = new PlainTextButton(this.leftPos + 70, this.topPos + 80, 36, 20, Component.translatable("gui.create_more_crying_obsidian.page_1help.button_empty1"), e -> {
			int x = Page1helpScreen.this.x;
			int y = Page1helpScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new Page1helpButtonMessage(6, x, y, z));
				Page1helpButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty1);
	}
}