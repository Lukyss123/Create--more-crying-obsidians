package net.mcreator.createmorecryingobsidian.custom;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

public class WheelModel {

    public static final ResourceLocation WHEEL_LOCATION =
            ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "block/reinforced_cogwheel");

    public static final PartialModel WHEEL = PartialModel.of(WHEEL_LOCATION);

    @EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ModelRegistration {
        @SubscribeEvent
        public static void onRegisterAdditional(ModelEvent.RegisterAdditional event) {
            event.register(ModelResourceLocation.standalone(WHEEL_LOCATION));
        }
    }
}