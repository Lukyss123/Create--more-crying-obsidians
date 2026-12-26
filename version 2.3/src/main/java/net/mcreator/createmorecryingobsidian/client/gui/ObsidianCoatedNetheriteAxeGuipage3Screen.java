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

import net.mcreator.createmorecryingobsidian.world.inventory.ObsidianCoatedNetheriteAxeGuipage3Menu;
import net.mcreator.createmorecryingobsidian.network.ObsidianCoatedNetheriteAxeGuipage3ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ObsidianCoatedNetheriteAxeGuipage3Screen extends AbstractContainerScreen<ObsidianCoatedNetheriteAxeGuipage3Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private ImageButton imagebutton_empty_button;
	private ImageButton imagebutton_empty_button1;
	private ImageButton imagebutton_empty_button2;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coated_netherite_axe_guipage_3.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_axe_inv.png");

	public ObsidianCoatedNetheriteAxeGuipage3Screen(ObsidianCoatedNetheriteAxeGuipage3Menu container, Inventory inventory, Component text) {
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
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.tooltip_obsidian_coated_netherite_ingot"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 9 && mouseX < leftPos + 120 && mouseY > topPos + 89 && mouseY < topPos + 97) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.tooltip_colorful_obsidian_dusts"), mouseX, mouseY);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_other"), 11, 6, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_obsidian_coated_netherite"), 8, 57, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_ingot_is_used_for_making"), 8, 65, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_on_lava_work_in_all_8_direction"), 8, 73, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_works_in_all_8_directions"), 8, 81, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_when_rightclick_on_a_block"), 8, 89, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_obsidian"), 8, 97, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_colorful_obsidian_dust"), 8, 105, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_hit_deals_the_most_damage_and_su"), 8, 113, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_subsequent_hits_deal_slightly"), 8, 121, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.label_causing_it_to_take_extra_damage"), 8, 129, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_axe_guipage_3.button_back"), e -> {
			int x = ObsidianCoatedNetheriteAxeGuipage3Screen.this.x;
			int y = ObsidianCoatedNetheriteAxeGuipage3Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ObsidianCoatedNetheriteAxeGuipage3ButtonMessage(0, x, y, z));
				ObsidianCoatedNetheriteAxeGuipage3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		imagebutton_empty_button = new ImageButton(this.leftPos + 9, this.topPos + 89, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ObsidianCoatedNetheriteAxeGuipage3Screen.this.x;
					int y = ObsidianCoatedNetheriteAxeGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteAxeGuipage3ButtonMessage(1, x, y, z));
						ObsidianCoatedNetheriteAxeGuipage3ButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button);
		imagebutton_empty_button1 = new ImageButton(this.leftPos + 78, this.topPos + 89, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ObsidianCoatedNetheriteAxeGuipage3Screen.this.x;
					int y = ObsidianCoatedNetheriteAxeGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteAxeGuipage3ButtonMessage(2, x, y, z));
						ObsidianCoatedNetheriteAxeGuipage3ButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_button1);
		imagebutton_empty_button2 = new ImageButton(this.leftPos + 44, this.topPos + 89, 50, 8,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_button.png")), e -> {
					int x = ObsidianCoatedNetheriteAxeGuipage3Screen.this.x;
					int y = ObsidianCoatedNetheriteAxeGuipage3Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteAxeGuipage3ButtonMessage(3, x, y, z));
						ObsidianCoatedNetheriteAxeGuipage3ButtonMessage.handleButtonAction(entity, 3, x, y, z);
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