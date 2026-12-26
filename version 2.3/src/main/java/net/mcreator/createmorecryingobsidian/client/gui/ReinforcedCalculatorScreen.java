package net.mcreator.createmorecryingobsidian.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.client.gui.widget.ExtendedSlider;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.world.inventory.ReinforcedCalculatorMenu;
import net.mcreator.createmorecryingobsidian.procedures.*;
import net.mcreator.createmorecryingobsidian.network.ReinforcedCalculatorButtonMessage;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModScreens;

import java.util.stream.Collectors;
import java.util.Arrays;

import com.mojang.blaze3d.systems.RenderSystem;

public class ReinforcedCalculatorScreen extends AbstractContainerScreen<ReinforcedCalculatorMenu> implements CreateMoreCryingObsidianModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox ReinforcedChoose;
	private Button button_back;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("create_more_crying_obsidian:textures/screens/reinforced_calculator.png");
	private ExtendedSlider ReinforcedRPM;

	public ReinforcedCalculatorScreen(ReinforcedCalculatorMenu container, Inventory inventory, Component text) {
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
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("ReinforcedChoose"))
				ReinforcedChoose.setValue(stringState);
		}
		if (elementType == 2 && elementState instanceof Number n) {
			if (name.equals("ReinforcedRPM"))
				ReinforcedRPM.setValue(n.doubleValue());
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		ReinforcedChoose.render(guiGraphics, mouseX, mouseY, partialTicks);
		boolean customTooltipShown = false;
		if (mouseX > leftPos + 28 && mouseX < leftPos + 89 && mouseY > topPos + 62 && mouseY < topPos + 73) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_you_can_use_arrows"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 25 && mouseX < leftPos + 147 && mouseY > topPos + 33 && mouseY < topPos + 55) {
			String hoverText = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
			if (hoverText != null) {
				guiGraphics.renderComponentTooltip(font, Arrays.stream(hoverText.split("\n")).map(Component::literal).collect(Collectors.toList()), mouseX, mouseY);
			}
			customTooltipShown = true;
		}
		if (EffectPinkTooltipGuiProcedure.execute(entity))
			if (mouseX > leftPos + 132 && mouseX < leftPos + 162 && mouseY > topPos + 109 && mouseY < topPos + 118) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_pink"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectYellowTooltipGuiProcedure.execute(entity))
			if (mouseX > leftPos + 100 && mouseX < leftPos + 157 && mouseY > topPos + 108 && mouseY < topPos + 114) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_yellow"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectBrown2TooltipGuiProcedure.execute(entity))
			if (mouseX > leftPos + 137 && mouseX < leftPos + 164 && mouseY > topPos + 108 && mouseY < topPos + 113) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_deals_5_damage_to_the_entity_tha"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectBrown2TooltipGuiProcedure.execute(entity))
			if (mouseX > leftPos + 137 && mouseX < leftPos + 164 && mouseY > topPos + 113 && mouseY < topPos + 119) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_all_entities_in_a_3x3_area_eve"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectYellowTooltip2SlowGuiProcedure.execute(entity))
			if (mouseX > leftPos + 100 && mouseX < leftPos + 157 && mouseY > topPos + 114 && mouseY < topPos + 119) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_empty"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectYellowTooltip2FastGuiProcedure.execute(entity))
			if (mouseX > leftPos + 100 && mouseX < leftPos + 157 && mouseY > topPos + 114 && mouseY < topPos + 119) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_empty1"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (EffectBrown1TooltipGuiProcedure.execute(entity))
			if (mouseX > leftPos + 96 && mouseX < leftPos + 127 && mouseY > topPos + 109 && mouseY < topPos + 119) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.tooltip_empty2"), mouseX, mouseY);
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
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (ReinforcedChoose.isFocused())
			return ReinforcedChoose.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
		return (this.getFocused() != null && this.isDragging() && button == 0) ? this.getFocused().mouseDragged(mouseX, mouseY, button, dragX, dragY) : super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String ReinforcedChooseValue = ReinforcedChoose.getValue();
		super.resize(minecraft, width, height);
		ReinforcedChoose.setValue(ReinforcedChooseValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.label_reinforced_obsidians_calculator"), 8, 10, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.label_choose_color"), 53, 25, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.label_choose_rpm"), 30, 64, -12829636, false);
		guiGraphics.drawString(this.font, EffektGuiProcedure.execute(entity), 9, 109, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.label_cooldown"), 9, 89, -12829636, false);
		guiGraphics.drawString(this.font, TargetLimitDurationGuiProcedure.execute(entity), 9, 99, -12829636, false);
		guiGraphics.drawString(this.font, EffectStrengthGuiProcedure.execute(entity), 9, 119, -12829636, false);
		guiGraphics.drawString(this.font, EffectDurationGuiProcedure.execute(entity), 9, 129, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.label_su_requirements"), 9, 79, -12829636, false);
		guiGraphics.drawString(this.font, ReinforcedCooldownGuiProcedure.execute(entity), 59, 89, -12829636, false);
		guiGraphics.drawString(this.font, SuRequirmentsGuiProcedure.execute(entity), 96, 79, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		ReinforcedChoose = new EditBox(this.font, this.leftPos + 26, this.topPos + 34, 120, 20, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.ReinforcedChoose"));
		ReinforcedChoose.setMaxLength(8192);
		ReinforcedChoose.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "ReinforcedChoose", content, false);
		});
		this.addWidget(this.ReinforcedChoose);
		button_back = Button.builder(Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.button_back"), e -> {
			int x = ReinforcedCalculatorScreen.this.x;
			int y = ReinforcedCalculatorScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ReinforcedCalculatorButtonMessage(0, x, y, z));
				ReinforcedCalculatorButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 65, this.topPos + 138, 45, 20).build();
		this.addRenderableWidget(button_back);
		ReinforcedRPM = new ExtendedSlider(this.leftPos + 97, this.topPos + 57, 50, 20, Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.ReinforcedRPM_prefix"),
				Component.translatable("gui.create_more_crying_obsidian.reinforced_calculator.ReinforcedRPM_suffix"), 1, 256, 128, 1, 0, true) {
			@Override
			protected void applyValue() {
				if (!menuStateUpdateActive)
					menu.sendMenuStateUpdate(entity, 2, "ReinforcedRPM", this.getValue(), false);
			}
		};
		this.addRenderableWidget(ReinforcedRPM);
		if (!menuStateUpdateActive)
			menu.sendMenuStateUpdate(entity, 2, "ReinforcedRPM", ReinforcedRPM.getValue(), false);
	}
}