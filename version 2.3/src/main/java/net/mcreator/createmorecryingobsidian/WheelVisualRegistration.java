/*package net.mcreator.createmorecryingobsidian.custom;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;

import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.visualization.SimpleBlockEntityVisualizer;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

@EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WheelVisualRegistration {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
//activated
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get());
//waiting
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get());
// čistý
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_YELLOW_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BROWN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WHITE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIME_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CYAN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ORANGE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GREEN_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_PINK_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GRAY_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_RED_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get());
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get());

// zbytek
		 registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER.get());
		//registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER_BIG.get());
		registerVisual(CreateMoreCryingObsidianModBlockEntities.COLORFUL_OBSIDIAN_BAREL.get());
        });
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerVisual(BlockEntityType<?> type) {
        SimpleBlockEntityVisualizer.builder((BlockEntityType<KineticBlockEntity>) type)
            .factory((context, blockEntity, partialTick) ->
                new SingleAxisRotatingVisual<>(context, blockEntity, partialTick, Models.partial(WheelModel.WHEEL)))
            .skipVanillaRender(be -> false)
            .apply();
    }
}*/
package net.mcreator.createmorecryingobsidian.custom;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;

import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.visualization.SimpleBlockEntityVisualizer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

@EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WheelVisualRegistration {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
//activated
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
//waiting
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
// čistý
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_YELLOW_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BROWN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WHITE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIME_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CYAN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ORANGE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GREEN_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_PINK_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GRAY_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_RED_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);
            registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get(), WheelModel.WHEEL);

// zbytek
		 registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER.get(), WheelModel.WHEEL);
		//registerVisual(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER_BIG.get());
		registerVisual(CreateMoreCryingObsidianModBlockEntities.COLORFUL_OBSIDIAN_BAREL.get(), WheelModelBarrel.WHEEL);
        });
    }

    private static void registerVisual(BlockEntityType<?> type, PartialModel model) {
    SimpleBlockEntityVisualizer.builder((BlockEntityType<KineticBlockEntity>) type)
        .factory((context, blockEntity, partialTick) ->
            new SingleAxisRotatingVisual<>(context, blockEntity, partialTick, Models.partial(model)))
        .skipVanillaRender(be -> false)
        .apply();
}
}