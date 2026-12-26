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

import net.mcreator.createmorecryingobsidian.world.inventory.CrackedObsidianGuipage3Menu;
import net.mcreator.createmorecryingobsidian.network.CrackedObsidianGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class CrackedObsidianGuipage3Screen extends AbstractContainerScreen<CrackedObsidianGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private ImageButton imagebutton_empty_button2;
	private ImageButton imagebutton_empty_button3;
	private ImageButton imagebutton_empty_button4;
	private ImageButton imagebutton_empty_button5;
	private ImageButton imagebutton_empty_button6;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/cracked_obsidian_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/cracked_obsidian_inv_2.png");

	public CrackedObsidianGuipage3Screen(CrackedObsidianGuipage3Menu container, Inventory inventory, Component text) {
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
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.tooltip_obsidian_coated_netherite_ingot"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 67 && mouseX < leftPos + 149 && mouseY > topPos + 109 && mouseY < topPos + 117) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.tooltip_obsidian_breaker"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 29 && mouseX < leftPos + 157 && mouseY > topPos + 119 && mouseY < topPos + 127) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.tooltip_obsidian_coated_netherite_pick"), mouseX, mouseY);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_other"), 45, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_obsidian_coated_netherite"), 8, 59, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_ingot_is_used_for_making"), 8, 68, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_on_lava_work_in_all_8_direction"), 8, 77, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_when_rightclick_on_a_block"), 8, 86, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_obsidian"), 8, 98, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_transform_it_into_cracked_obsidi"), 8, 107, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_obsidian_coated_netherite_pickax"), 8, 117, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.label_abilities"), 8, 126, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.cracked_obsidian_guipage_3.button_back"), e -> {
			int x = CrackedObsidianGuipage3Screen.this.x;
			int y = CrackedObsidianGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(0, x, y, z));
				CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		imagebutton_empty_button2 = new ImageButton(this.leftPos + 67, this.topPos + 109, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = CrackedObsidianGuipage3Screen.this.x;
					int y = CrackedObsidianGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(1, x, y, z));
						CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button2);
		imagebutton_empty_button3 = new ImageButton(this.leftPos + 99, this.topPos + 109, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = CrackedObsidianGuipage3Screen.this.x;
					int y = CrackedObsidianGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(2, x, y, z));
						CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button3);
		imagebutton_empty_button4 = new ImageButton(this.leftPos + 28, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = CrackedObsidianGuipage3Screen.this.x;
					int y = CrackedObsidianGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(3, x, y, z));
						CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button4);
		imagebutton_empty_button5 = new ImageButton(this.leftPos + 76, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = CrackedObsidianGuipage3Screen.this.x;
					int y = CrackedObsidianGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(4, x, y, z));
						CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button5);
		imagebutton_empty_button6 = new ImageButton(this.leftPos + 108, this.topPos + 118, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = CrackedObsidianGuipage3Screen.this.x;
					int y = CrackedObsidianGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new CrackedObsidianGuipage3ButtonMessage(5, x, y, z));
						CrackedObsidianGuipage3ButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button6);
	}
}