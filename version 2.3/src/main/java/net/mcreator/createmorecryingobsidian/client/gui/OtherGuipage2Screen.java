package net.mcreator.createmorecryingobsidian.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.createmorecryingobsidian.world.inventory.OtherGuipage2Menu;
import net.mcreator.createmorecryingobsidian.procedures.PotionGui3Procedure;
import net.mcreator.createmorecryingobsidian.procedures.PotionGui2Procedure;
import net.mcreator.createmorecryingobsidian.procedures.PotionGui1Procedure;
import net.mcreator.createmorecryingobsidian.procedures.DustguiProcedure;
import net.mcreator.createmorecryingobsidian.procedures.DustguiNotProcedure;
import net.mcreator.createmorecryingobsidian.network.OtherGuipage2ButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class OtherGuipage2Screen extends AbstractContainerScreen<OtherGuipage2Menu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private Button button_empty;
	private Button button_empty1;
	private Button button_empty2;
	private Button button_empty3;
	private Button button_empty4;
	private Button button_empty5;
	private Button button_empty6;
	private Button button_empty7;
	private Button button_empty8;
	private Button button_empty9;
	private ImageButton imagebutton_other_gui;
	private ImageButton imagebutton_obsidian_coated_netherite_ingot;
	private ImageButton imagebutton_obsidian_staff_inv;
	private ImageButton imagebutton_obsidian_core_inv;
	private ImageButton imagebutton_obsidian_breaker_inv;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/other_guipage_2.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/cracked_obsidian_inv_2.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/compmacted_colorful_obsidian_dust_inv.png");
	private static final ResourceLocation IMAGE_2 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_dust_inv.png");
	private static final ResourceLocation IMAGE_3 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/better_slow_faling_inv.png");
	private static final ResourceLocation IMAGE_4 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/lingering_potion_of_better_slow_falling_inv.png");
	private static final ResourceLocation IMAGE_5 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/splash_potion_of_better_slow_falling_inv.png");
	private static final ResourceLocation IMAGE_6 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/heavy_shield_inv.png");
	private static final ResourceLocation IMAGE_7 = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/reinforced_crying_obsidian_launcher.png");

	public OtherGuipage2Screen(OtherGuipage2Menu container, Inventory inventory, Component text) {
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
		if (mouseX > leftPos + 124 && mouseX < leftPos + 160 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_colorful_dusts"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 88 && mouseX < leftPos + 124 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_activator"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 52 && mouseX < leftPos + 88 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_coated_netherite_ingot"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 16 && mouseX < leftPos + 52 && mouseY > topPos + 20 && mouseY < topPos + 56) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_staff"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 16 && mouseX < leftPos + 52 && mouseY > topPos + 56 && mouseY < topPos + 92) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_breaker"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 52 && mouseX < leftPos + 88 && mouseY > topPos + 56 && mouseY < topPos + 92) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_upgrade"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 124 && mouseX < leftPos + 160 && mouseY > topPos + 56 && mouseY < topPos + 92) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_cracked_obsidian"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 88 && mouseX < leftPos + 124 && mouseY > topPos + 56 && mouseY < topPos + 92) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_obsidian_core"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 88 && mouseX < leftPos + 124 && mouseY > topPos + 92 && mouseY < topPos + 128) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_better_slow_faling"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 52 && mouseX < leftPos + 88 && mouseY > topPos + 92 && mouseY < topPos + 128) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.tooltip_reinforced_crying_obsidian_launc"), mouseX, mouseY);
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
		guiGraphics.blit(IMAGE_0, this.leftPos + 124, this.topPos + 56, 0, 0, 36, 36, 36, 36);
		if (DustguiNotProcedure.execute(entity)) {
			guiGraphics.blit(IMAGE_1, this.leftPos + 124, this.topPos + 20, 0, 0, 36, 36, 36, 36);
		}
		if (DustguiProcedure.execute(entity)) {
			guiGraphics.blit(IMAGE_2, this.leftPos + 124, this.topPos + 20, 0, 0, 36, 36, 36, 36);
		}
		if (PotionGui1Procedure.execute(entity)) {
			guiGraphics.blit(IMAGE_3, this.leftPos + 88, this.topPos + 92, 0, 0, 36, 36, 36, 36);
		}
		if (PotionGui3Procedure.execute(entity)) {
			guiGraphics.blit(IMAGE_4, this.leftPos + 88, this.topPos + 92, 0, 0, 36, 36, 36, 36);
		}
		if (PotionGui2Procedure.execute(entity)) {
			guiGraphics.blit(IMAGE_5, this.leftPos + 88, this.topPos + 92, 0, 0, 36, 36, 36, 36);
		}
		guiGraphics.blit(IMAGE_6, this.leftPos + 52, this.topPos + 56, 0, 0, 36, 36, 36, 36);
		guiGraphics.blit(IMAGE_7, this.leftPos + 52, this.topPos + 92, 0, 0, 36, 36, 36, 36);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.label_other"), 78, 5, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_back"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(0, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		button_empty = new PlainTextButton(this.leftPos + 124, this.topPos + 20, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(1, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty);
		button_empty1 = new PlainTextButton(this.leftPos + 124, this.topPos + 36, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty1"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(2, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty1);
		button_empty2 = new PlainTextButton(this.leftPos + 124, this.topPos + 56, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty2"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(3, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty2);
		button_empty3 = new PlainTextButton(this.leftPos + 124, this.topPos + 72, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty3"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(4, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty3);
		button_empty4 = new PlainTextButton(this.leftPos + 88, this.topPos + 91, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty4"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(5, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty4);
		button_empty5 = new PlainTextButton(this.leftPos + 88, this.topPos + 108, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty5"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(6, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty5);
		button_empty6 = new PlainTextButton(this.leftPos + 52, this.topPos + 56, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty6"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(7, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty6);
		button_empty7 = new PlainTextButton(this.leftPos + 52, this.topPos + 72, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty7"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(8, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty7);
		button_empty8 = new PlainTextButton(this.leftPos + 52, this.topPos + 92, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty8"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(9, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty8);
		button_empty9 = new PlainTextButton(this.leftPos + 52, this.topPos + 108, 36, 20, Component.translatable("gui.create_more_crying_obsidian.other_guipage_2.button_empty9"), e -> {
			int x = OtherGuipage2Screen.this.x;
			int y = OtherGuipage2Screen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(10, x, y, z));
				OtherGuipage2ButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		}, this.font);
		this.addRenderableWidget(button_empty9);
		imagebutton_other_gui = new ImageButton(this.leftPos + 88, this.topPos + 20, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/other_gui.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/other_gui.png")), e -> {
					int x = OtherGuipage2Screen.this.x;
					int y = OtherGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(11, x, y, z));
						OtherGuipage2ButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_other_gui);
		imagebutton_obsidian_coated_netherite_ingot = new ImageButton(this.leftPos + 52, this.topPos + 20, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/blaze_blade_inv.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/blaze_blade_inv.png")), e -> {
					int x = OtherGuipage2Screen.this.x;
					int y = OtherGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(12, x, y, z));
						OtherGuipage2ButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_coated_netherite_ingot);
		imagebutton_obsidian_staff_inv = new ImageButton(this.leftPos + 16, this.topPos + 20, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_staff_inv.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_staff_inv.png")), e -> {
					int x = OtherGuipage2Screen.this.x;
					int y = OtherGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(13, x, y, z));
						OtherGuipage2ButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_staff_inv);
		imagebutton_obsidian_core_inv = new ImageButton(this.leftPos + 88, this.topPos + 56, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/broken_sword_inv.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/broken_sword_inv.png")), e -> {
					int x = OtherGuipage2Screen.this.x;
					int y = OtherGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(14, x, y, z));
						OtherGuipage2ButtonMessage.handleButtonAction(entity, 14, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_core_inv);
		imagebutton_obsidian_breaker_inv = new ImageButton(this.leftPos + 16, this.topPos + 56, 36, 36,
				new WidgetSprites(ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_breaker_inv.png"), ResourceLocation.parse("create_more_crying_obsidian:textures/screens/obsidian_breaker_inv.png")), e -> {
					int x = OtherGuipage2Screen.this.x;
					int y = OtherGuipage2Screen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new OtherGuipage2ButtonMessage(15, x, y, z));
						OtherGuipage2ButtonMessage.handleButtonAction(entity, 15, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_obsidian_breaker_inv);
	}
}