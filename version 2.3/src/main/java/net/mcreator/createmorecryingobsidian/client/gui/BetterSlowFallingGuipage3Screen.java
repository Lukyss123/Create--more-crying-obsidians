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

import net.mcreator.createmorecryingobsidian.world.inventory.BetterSlowFallingGuipage3Menu;
import net.mcreator.createmorecryingobsidian.network.BetterSlowFallingGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class BetterSlowFallingGuipage3Screen extends AbstractContainerScreen<BetterSlowFallingGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private ImageButton imagebutton_empty_button;
	private ImageButton imagebutton_empty_button1;
	private ImageButton imagebutton_empty_button2;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/better_slow_falling_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/splash_potion_of_better_slow_falling_inv.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/better_slow_faling_inv.png");
	private static final ResourceLocation IMAGE_2 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/lingering_potion_of_better_slow_falling_inv.png");

	public BetterSlowFallingGuipage3Screen(BetterSlowFallingGuipage3Menu container, Inventory inventory, Component text) {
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
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.tooltip_obsidian_coated_netherite_ingot"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 33 && mouseX < leftPos + 69 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.tooltip_potion_of_better_slow_falling"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 105 && mouseX < leftPos + 141 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.tooltip_lingering_potion_of_better_slow"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 6 && mouseX < leftPos + 119 && mouseY > topPos + 118 && mouseY < topPos + 126) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.tooltip_colorful_obsidian_dusts"), mouseX, mouseY);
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
		guiGraphics.blit(IMAGE_1, this.leftPos + 33, this.topPos + 20, 0, 0, 36, 36, 36, 36);
		guiGraphics.blit(IMAGE_2, this.leftPos + 105, this.topPos + 20, 0, 0, 36, 36, 36, 36);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_other"), 41, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_f"), 8, 59, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_slow_falling_but_you_will_fall_s"), 8, 68, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_slower_only_in_certain_height"), 8, 77, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_is_crafted_with_potion_of_slow_f"), 8, 89, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_potion_of_slow_falling"), 8, 98, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_empty"), 56, 107, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.label_colorful_obsidian_dust"), 8, 116, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.better_slow_falling_guipage_3.button_back"), e -> {
			int x = BetterSlowFallingGuipage3Screen.this.x;
			int y = BetterSlowFallingGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new BetterSlowFallingGuipage3ButtonMessage(0, x, y, z));
				BetterSlowFallingGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		imagebutton_empty_button = new ImageButton(this.leftPos + 6, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = BetterSlowFallingGuipage3Screen.this.x;
					int y = BetterSlowFallingGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new BetterSlowFallingGuipage3ButtonMessage(1, x, y, z));
						BetterSlowFallingGuipage3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button);
		imagebutton_empty_button1 = new ImageButton(this.leftPos + 69, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = BetterSlowFallingGuipage3Screen.this.x;
					int y = BetterSlowFallingGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new BetterSlowFallingGuipage3ButtonMessage(2, x, y, z));
						BetterSlowFallingGuipage3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button1);
		imagebutton_empty_button2 = new ImageButton(this.leftPos + 34, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = BetterSlowFallingGuipage3Screen.this.x;
					int y = BetterSlowFallingGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new BetterSlowFallingGuipage3ButtonMessage(3, x, y, z));
						BetterSlowFallingGuipage3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button2);
	}
}