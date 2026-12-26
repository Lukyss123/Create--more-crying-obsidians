package net.mcreator.createmorecryingobsidian;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;

import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import org.slf4j.Logger;

import java.util.function.BiConsumer;

public class ReinforcedObsidiansScenes {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static BlockState state(String id) {
        ResourceLocation key = ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", id);
        if (!BuiltInRegistries.BLOCK.containsKey(key)) {
            LOGGER.error("[Ponder] Neznámý blok: {}", key);
            return Blocks.AIR.defaultBlockState();
        }
        return BuiltInRegistries.BLOCK.get(key).defaultBlockState();
    }

    private static ItemStack item(String id) {
        ResourceLocation key = ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", id);
        if (!BuiltInRegistries.ITEM.containsKey(key)) {
            LOGGER.error("[Ponder] Neznámý item: {}", key);
            return ItemStack.EMPTY;
        }
        return new ItemStack(BuiltInRegistries.ITEM.get(key));
    }

    private static void activate(CreateSceneBuilder scene, SceneBuildingUtil util, BlockPos block, String waiting, String activated,
                                 ItemStack finalItem, int rpm, String waitingText, String activatedText) {
        Vec3 top = util.vector().topOf(block);
        int x = block.getX();
        int y = block.getY();
        int z = block.getZ();

        scene.overlay().showControls(top, Pointing.DOWN, 40).rightClick().withItem(item("obsidian_activator"));
        scene.idle(20);
        scene.world().setBlock(block, state(waiting), true);
        scene.world().setKineticSpeed(util.select().position(x, y, z), rpm);
        scene.overlay().showText(70)
            .text(waitingText)
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.overlay().showControls(top, Pointing.DOWN, 40).rightClick().withItem(finalItem);
        scene.idle(20);
        scene.world().setBlock(block, state(activated), true);
        scene.world().setKineticSpeed(util.select().position(x, y, z), rpm);
        scene.overlay().showText(70)
            .text(activatedText)
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);
    }

    /** Svislý výstřel bez posouvání pohledu: vesničan vyletí nahoru a spadne zpátky. */
    private static void verticalFlight(CreateSceneBuilder scene, Vec3 start, double height, int ticks, Runnable onLaunch) {
        var link = scene.world().createEntity(level -> {
            Villager v = EntityType.VILLAGER.create(level);
            v.setPos(start.x, start.y, start.z);
            v.xo = start.x;
            v.yo = start.y;
            v.zo = start.z;
            v.setNoGravity(true);
            v.setNoAi(true);
            return v;
        });
        scene.idle(10);
        onLaunch.run();

        for (int t = 1; t <= ticks; t++) {
            double s = (double) t / ticks;
            double py = start.y + height * (1 - (1 - s) * (1 - s));
            scene.world().modifyEntity(link, e -> {
                e.xo = e.getX();
                e.yo = e.getY();
                e.zo = e.getZ();
                e.setPos(start.x, py, start.z);
            });
            scene.idle(1);
        }
        for (int t = 1; t <= ticks; t++) {
            double s = (double) t / ticks;
            double py = start.y + height - height * s * s;
            scene.world().modifyEntity(link, e -> {
                e.xo = e.getX();
                e.yo = e.getY();
                e.zo = e.getZ();
                e.setPos(start.x, py, start.z);
            });
            scene.idle(1);
        }
        scene.world().modifyEntity(link, e -> e.discard());
        scene.idle(10);
    }

    /**
     * Výstřel s "kamerou": při stoupání stavba odjíždí dolů a vesničan zůstává ve středu obrazu.
     * Nahoře se sledování zastaví, vesničan pak letí do strany a padá sám. Nakonec se stavba vrátí.
     */
    private static void followFlight(CreateSceneBuilder scene, BiConsumer<Vec3, Integer> moveWorld, Vec3 start,
                                     double height, double distance, double dirX, double dirZ,
                                     int riseTicks, int sideTicks, Runnable onLaunch) {
        var link = scene.world().createEntity(level -> {
            Villager v = EntityType.VILLAGER.create(level);
            v.setPos(start.x, start.y, start.z);
            v.xo = start.x;
            v.yo = start.y;
            v.zo = start.z;
            v.setNoGravity(true);
            v.setNoAi(true);
            return v;
        });
        scene.idle(10);
        onLaunch.run();

        // 1) stoupání: stavba klesá, vesničan zůstává na místě
        moveWorld.accept(new Vec3(0, -height, 0), riseTicks);
        scene.idle(riseTicks);

        // 2) nahoře se sledování zastaví: vesničan letí do strany a padá
        for (int t = 1; t <= sideTicks; t++) {
            double s = (double) t / sideTicks;
            double px = start.x + dirX * distance * s;
            double pz = start.z + dirZ * distance * s;
            double py = start.y - height * s * s;
            scene.world().modifyEntity(link, e -> {
                e.xo = e.getX();
                e.yo = e.getY();
                e.zo = e.getZ();
                e.setPos(px, py, pz);
            });
            scene.idle(1);
        }
        scene.world().modifyEntity(link, e -> e.discard());

        // 3) stavba se vrátí na původní místo
        moveWorld.accept(new Vec3(0, height, 0), 20);
        scene.idle(25);
    }

    public static void intro(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        scene.title("reinforced_obsidians", "Reinforced Obsidians");
        scene.configureBasePlate(0, 0, 3);

        BlockPos shaft = util.grid().at(1, 0, 1);
        BlockPos block = util.grid().at(1, 1, 1);
        Vec3 top = util.vector().topOf(block);

        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().position(1, 1, 1), Direction.DOWN);
        scene.idle(15);

        scene.overlay().showText(70)
            .text("Reinforced obsidians need rotation to work.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.world().setKineticSpeed(util.select().fromTo(1, 0, 1, 1, 1, 1), 64);
        scene.effects().rotationSpeedIndicator(shaft);
        scene.idle(20);

        activate(scene, util, block, "reinforced_waiting_colorful_crying_obsidian", "reinforced_activated_colorful_crying_obsidian",
            item("flying_essence"), 64,
            "Right-click one with an Obsidian Activator and it will wait for its item.",
            "Then right-click it with the item of its color to activate it.");

        scene.overlay().showText(70)
            .text("Each color can be used a limited number of times before it needs its item again.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.overlay().showText(70)
            .text("The brown and yellow crying ones never run out, so they only need it once.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.world().setKineticSpeed(util.select().fromTo(1, 0, 1, 1, 1, 1), 256);
        scene.effects().rotationSpeedIndicator(shaft);
        scene.overlay().showText(70)
            .text("At 256 RPM, every color gets an improved effect.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.overlay().showText(70)
            .text("Yellow and brown ones also affect an area around them.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.overlay().showText(70)
            .text("Type /cmco_help in chat to see what each color does.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);
    }

    public static void crying(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        scene.title("reinforced_crying_obsidian", "Reinforced Crying Obsidian");
        scene.configureBasePlate(0, 0, 3);

        BlockPos shaft = util.grid().at(1, 0, 1);
        BlockPos block = util.grid().at(1, 1, 1);
        BlockPos east = util.grid().at(2, 1, 1);
        BlockPos diagonal = util.grid().at(2, 1, 2);
        Vec3 top = util.vector().topOf(block);

        // celá stavba (podlaha, hřídel, blok i místa pro launcher) je jedna samostatná část, kterou jde posouvat
        var world = scene.world().showIndependentSection(util.select().fromTo(0, 0, 0, 2, 1, 2), Direction.UP);
        BiConsumer<Vec3, Integer> moveWorld = (v, t) -> scene.world().moveSection(world, v, t);
        scene.idle(20);

        scene.overlay().showText(70)
            .text("Reinforced Crying Obsidian needs rotation to work.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);

        scene.world().setKineticSpeed(util.select().fromTo(1, 0, 1, 1, 1, 1), 64);
        scene.effects().rotationSpeedIndicator(shaft);
        scene.idle(20);

        activate(scene, util, block, "reinforced_waiting_crying_obsidian", "reinforced_activated_crying_obsidian",
            new ItemStack(Items.SHULKER_SHELL), 64,
            "Right-click it with an Obsidian Activator to make it wait for its item.",
            "Then right-click it with a Shulker Shell to activate it.");

        verticalFlight(scene, top, 3, 30, () ->
            scene.overlay().showText(80)
                .text("Anything standing on it is launched into the air. The faster it spins, the higher it goes.")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(top));

        scene.world().setKineticSpeed(util.select().fromTo(1, 0, 1, 1, 1, 1), 256);
        scene.effects().rotationSpeedIndicator(shaft);
        scene.idle(10);

        verticalFlight(scene, top, 5, 40, () ->
            scene.overlay().showText(80)
                .text("At maximum speed it launches much higher.")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(top));

        scene.world().setBlock(east, state("reinforced_launcher"), false);
        scene.idle(20);

        followFlight(scene, moveWorld, top, 7, 6, 1, 0, 40, 50, () ->
            scene.overlay().showText(80)
                .text("Place a Reinforced Launcher next to it, and at maximum speed things are also thrown sideways.")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().topOf(east)));

        scene.world().setBlock(east, Blocks.AIR.defaultBlockState(), false);
        scene.world().setBlock(diagonal, state("reinforced_launcher"), false);
        scene.idle(20);

        followFlight(scene, moveWorld, top, 7, 6, 0.7071, 0.7071, 40, 50, () ->
            scene.overlay().showText(80)
                .text("A launcher placed diagonally throws them diagonally.")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().topOf(diagonal)));

        scene.overlay().showText(70)
            .text("Type /cmco_help in chat to see how high each speed launches you.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(top);
        scene.idle(80);
    }
}