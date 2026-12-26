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

import net.mcreator.createmorecryingobsidian.world.inventory.ObsidianCoatedNetheriteToolsGuipage2Menu;
import net.mcreator.createmorecryingobsidian.procedures.DustguiProcedure;
import net.mcreator.createmorecryingobsidian.procedures.DustguiNotProcedure;
import net.mcreator.createmorecryingobsidian.network.ObsidianCoatedNetheriteToolsGuipage2ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ObsidianCoatedNetheriteToolsGuipage2Screen extends AbstractContainerScreen<ObsidianCoatedNetheriteToolsGuipage2Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private ImageButton imagebutton_obsidian_coate_netherite_sword_i;
	private ImageButton imagebutton_obsidian_coate_netherite_axe_inv;
	private ImageButton imagebutton_obsidian_coate_netherite_pickaxe;
	private ImageButton imagebutton_better_slow_faling_inv;
	private ImageButton imagebutton_obsidian_coate_netherite_hoe_inv;
	private ImageButton imagebutton_obsidian_walkers_inv;
	private ImageButton imagebutton_empty_buton_small;
	private ImageButton imagebutton_empty_buton_small1;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coated_netherite_tools_guipage_2.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/compmacted_colorful_obsidian_dust_inv.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/inv_inv.png");
	private static final ResourceLocation IMAGE_2 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_dust_inv.png");

	public ObsidianCoatedNetheriteToolsGuipage2Screen(ObsidianCoatedNetheriteToolsGuipage2Menu container, Inventory inventory, Component text) {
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
		if (mouseX > leftPos + 34 && mouseX < leftPos + 70 && mouseY > topPos + 38 && mouseY < topPos + 74) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_coated_netherite_sword"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 70 && mouseX < leftPos + 106 && mouseY > topPos + 38 && mouseY < topPos + 74) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_coated_netherite_axe"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 106 && mouseX < leftPos + 142 && mouseY > topPos + 38 && mouseY < topPos + 74) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_coated_netherite_pickax"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 34 && mouseX < leftPos + 70 && mouseY > topPos + 74 && mouseY < topPos + 110) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_coated_netherite_showel"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 70 && mouseX < leftPos + 106 && mouseY > topPos + 74 && mouseY < topPos + 110) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_coated_netherite_hoe"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 106 && mouseX < leftPos + 142 && mouseY > topPos + 74 && mouseY < topPos + 110) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_obsidian_walkers"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 143 && mouseX < leftPos + 161 && mouseY > topPos + 139 && mouseY < topPos + 157) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_colorful_obsidian_dusts"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 15 && mouseX < leftPos + 33 && mouseY > topPos + 139 && mouseY < topPos + 157) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.tooltip_what_do_you_mean_bottom_right_sl"), mouseX, mouseY);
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
		if (DustguiNotProcedure.execute(entity)) {
			guiGraphics.blit(IMAGE_0, this.leftPos + 143, this.topPos + 139, 0, 0, 18, 18, 18, 18);
		}
		guiGraphics.blit(IMAGE_1, this.leftPos + 15, this.topPos + 139, 0, 0, 18, 18, 18, 18);
		if (DustguiProcedure.execute(entity)) {
			guiGraphics.blit(IMAGE_2, this.leftPos + 143, this.topPos + 139, 0, 0, 18, 18, 18, 18);
		}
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.label_other"), 24, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.label_tools"), 74, 16, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.obsidian_coated_netherite_tools_guipage_2.button_back"), e -> {
			int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
			int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(0, x, y, z));
				ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		imagebutton_obsidian_coate_netherite_sword_i = new ImageButton(this.leftPos + 106, this.topPos + 38, 36, 36, new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_pickaxe_inv.png"),
				ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_pickaxe_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(1, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_coate_netherite_sword_i);
		imagebutton_obsidian_coate_netherite_axe_inv = new ImageButton(this.leftPos + 70, this.topPos + 38, 36, 36, new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coated_netherite_axe_new_inv.png"),
				ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coated_netherite_axe_new_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(2, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_coate_netherite_axe_inv);
		imagebutton_obsidian_coate_netherite_pickaxe = new ImageButton(this.leftPos + 34, this.topPos + 74, 36, 36, new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_showel_inv.png"),
				ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_showel_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(3, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_coate_netherite_pickaxe);
		imagebutton_better_slow_faling_inv = new ImageButton(this.leftPos + 34, this.topPos + 38, 36, 36, new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_sword_inv.png"),
				ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_sword_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(4, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_better_slow_faling_inv);
		imagebutton_obsidian_coate_netherite_hoe_inv = new ImageButton(this.leftPos + 70, this.topPos + 74, 36, 36, new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_hoe_inv.png"),
				ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_coate_netherite_hoe_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(5, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_coate_netherite_hoe_inv);
		imagebutton_obsidian_walkers_inv = new ImageButton(this.leftPos + 106, this.topPos + 74, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_walkers_inv.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_walkers_inv.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(6, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_walkers_inv);
		imagebutton_empty_buton_small = new ImageButton(this.leftPos + 15, this.topPos + 139, 18, 18,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_buton_small.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_buton_small.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(7, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_buton_small);
		imagebutton_empty_buton_small1 = new ImageButton(this.leftPos + 143, this.topPos + 139, 18, 18,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_buton_small.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/empty_buton_small.png")), e -> {
					int x = ObsidianCoatedNetheriteToolsGuipage2Screen.this.x;
					int y = ObsidianCoatedNetheriteToolsGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ObsidianCoatedNetheriteToolsGuipage2ButtonMessage(8, x, y, z));
						ObsidianCoatedNetheriteToolsGuipage2ButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_empty_buton_small1);
	}
}