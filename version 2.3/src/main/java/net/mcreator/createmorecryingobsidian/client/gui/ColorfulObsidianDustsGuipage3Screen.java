package net.mcreator.createmorecryingobsidian.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.createmorecryingobsidian.world.inventory.ColorfulObsidianDustsGuipage3Menu;
import net.mcreator.createmorecryingobsidian.network.ColorfulObsidianDustsGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ColorfulObsidianDustsGuipage3Screen extends AbstractContainerScreen<ColorfulObsidianDustsGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private ImageButton imagebutton_empty_button;
	private ImageButton imagebutton_empty_button1;
	private ImageButton imagebutton_empty_button2;
	private ImageButton imagebutton_empty_button3;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/colorful_obsidian_dusts_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_dust_inv.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/compmacted_colorful_obsidian_dust_inv.png");

	public ColorfulObsidianDustsGuipage3Screen(ColorfulObsidianDustsGuipage3Menu container, Inventory inventory, Component text) {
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
		if (mouseX > leftPos + 51 && mouseX < leftPos + 87 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.tooltip_colorful_obsidian_dust"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 87 && mouseX < leftPos + 123 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.tooltip_compacted_colorful_obsidian_dust"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 7 && mouseX < leftPos + 164 && mouseY > topPos + 91 && mouseY < topPos + 99) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.tooltip_obsidian_coated_netherite_too"), mouseX, mouseY);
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
		guiGraphics.blit(IMAGE_0, this.leftPos + 51, this.topPos + 20, 0, 0, 36, 36, 36, 36);
		guiGraphics.blit(IMAGE_1, this.leftPos + 87, this.topPos + 20, 0, 0, 36, 36, 36, 36);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_obsidian_activator"), 30, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_colorful_obsidian_dust_are_used"), 8, 59, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_used_for_crafting_and"), 8, 69, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_for_obsidian_coated_netherite_to"), 8, 89, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_a_magical_energy_for"), 8, 79, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_colorful_dust_1_uses"), 8, 100, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_compacted_colorful_dust_10_uses"), 8, 119, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_10_usess"), 8, 127, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.label_1_use_sec"), 8, 108, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.colorful_obsidian_dusts_guipage_3.button_back"), e -> {
			int x = ColorfulObsidianDustsGuipage3Screen.this.x;
			int y = ColorfulObsidianDustsGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ColorfulObsidianDustsGuipage3ButtonMessage(0, x, y, z));
				ColorfulObsidianDustsGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		imagebutton_empty_button = new ImageButton(this.leftPos + 7, this.topPos + 91, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ColorfulObsidianDustsGuipage3Screen.this.x;
					int y = ColorfulObsidianDustsGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ColorfulObsidianDustsGuipage3ButtonMessage(1, x, y, z));
						ColorfulObsidianDustsGuipage3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button);
		imagebutton_empty_button1 = new ImageButton(this.leftPos + 114, this.topPos + 91, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ColorfulObsidianDustsGuipage3Screen.this.x;
					int y = ColorfulObsidianDustsGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ColorfulObsidianDustsGuipage3ButtonMessage(2, x, y, z));
						ColorfulObsidianDustsGuipage3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button1);
		imagebutton_empty_button2 = new ImageButton(this.leftPos + 64, this.topPos + 91, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ColorfulObsidianDustsGuipage3Screen.this.x;
					int y = ColorfulObsidianDustsGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ColorfulObsidianDustsGuipage3ButtonMessage(3, x, y, z));
						ColorfulObsidianDustsGuipage3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button2);
		imagebutton_empty_button3 = new ImageButton(this.leftPos + 33, this.topPos + 91, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ColorfulObsidianDustsGuipage3Screen.this.x;
					int y = ColorfulObsidianDustsGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ColorfulObsidianDustsGuipage3ButtonMessage(4, x, y, z));
						ColorfulObsidianDustsGuipage3ButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button3);
	}
}