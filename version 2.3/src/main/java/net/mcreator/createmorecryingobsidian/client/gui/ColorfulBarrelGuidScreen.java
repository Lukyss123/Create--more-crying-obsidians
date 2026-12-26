package net.mcreator.createmorecryingobsidian.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.world.inventory.ColorfulBarrelGuidMenu;
import net.mcreator.createmorecryingobsidian.procedures.ColorfulBarrelGuidWhileThisGUIIsOpenTickProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ColorfulBarrelGuidScreen extends AbstractContainerScreen<ColorfulBarrelGuidMenu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox cordx;
	private EditBox cordy;
	private EditBox cordz;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/colorful_barrel_guid.png");

	public ColorfulBarrelGuidScreen(ColorfulBarrelGuidMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 214;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("cordx"))
				cordx.setValue(stringState);
			else if (name.equals("cordy"))
				cordy.setValue(stringState);
			else if (name.equals("cordz"))
				cordz.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		cordx.render(guiGraphics, mouseX, mouseY, partialTicks);
		cordy.render(guiGraphics, mouseX, mouseY, partialTicks);
		cordz.render(guiGraphics, mouseX, mouseY, partialTicks);
		if (ColorfulBarrelGuidWhileThisGUIIsOpenTickProcedure.execute(world, entity) instanceof LivingEntity livingEntity) {
			CreateMoreCryingObsidianModScreens.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + 88, this.topPos + 117, 97, 0f, 0, livingEntity);
		}
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (cordx.isFocused())
			return cordx.keyPressed(key, b, c);
		if (cordy.isFocused())
			return cordy.keyPressed(key, b, c);
		if (cordz.isFocused())
			return cordz.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String cordxValue = cordx.getValue();
		String cordyValue = cordy.getValue();
		String cordzValue = cordz.getValue();
		super.resize(minecraft, width, height);
		cordx.setValue(cordxValue);
		cordy.setValue(cordyValue);
		cordz.setValue(cordzValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_barrel_guid.label_inventory"), 7, 121, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.colorful_barrel_guid.label_colorful_obsidian_barrel"), 7, 6, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		cordx = new EditBox(this.font, this.leftPos + 59, this.topPos + -368, 120, 20, Component.translatable("gui.create_more_crying_obsidian.colorful_barrel_guid.cordx"));
		cordx.setMaxLength(8192);
		cordx.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "cordx", content, false);
		});
		this.addWidget(this.cordx);
		cordy = new EditBox(this.font, this.leftPos + 70, this.topPos + -370, 120, 20, Component.translatable("gui.create_more_crying_obsidian.colorful_barrel_guid.cordy"));
		cordy.setMaxLength(8192);
		cordy.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "cordy", content, false);
		});
		this.addWidget(this.cordy);
		cordz = new EditBox(this.font, this.leftPos + 72, this.topPos + -366, 120, 20, Component.translatable("gui.create_more_crying_obsidian.colorful_barrel_guid.cordz"));
		cordz.setMaxLength(8192);
		cordz.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "cordz", content, false);
		});
		this.addWidget(this.cordz);
	}
}