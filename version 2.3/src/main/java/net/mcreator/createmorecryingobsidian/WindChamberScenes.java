package net.mcreator.createmorecryingobsidian;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;

import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import net.mcreator.createmorecryingobsidian.block.WindChamberBlock;

public class WindChamberScenes {

    public static void intro(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        scene.title("wind_chamber_intro", "Wind Centrifuge");
        scene.configureBasePlate(0, 0, 5);

        BlockPos shaft = util.grid().at(1, 0, 1);
        BlockPos chamber = util.grid().at(1, 1, 1);
        BlockPos fan = util.grid().at(1, 1, 4);
        BlockPos catalyst = util.grid().at(1, 1, 3);

        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);

        scene.world().showSection(util.select().position(1, 0, 1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().position(1, 1, 1), Direction.DOWN);
        scene.idle(15);

        scene.overlay().showText(60)
            .text("Wind Centrifuge needs rotation from below.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(65);

        scene.world().setKineticSpeed(util.select().fromTo(2, 0, 2, 2, 1, 2), 128);
        scene.effects().rotationSpeedIndicator(shaft);
        scene.idle(20);

        scene.world().showSection(util.select().position(1, 1, 4), Direction.NORTH);
        scene.idle(15);

        scene.overlay().showText(60)
            .text("A fan has to blow into the vent on the back of the chamber.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(fan));
        scene.idle(70);

        scene.overlay().showText(60)
            .text("What the wind passes through decides how it processes items.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(catalyst));
        scene.idle(70);

        scene.world().setBlock(catalyst, Blocks.WATER.defaultBlockState(), false);
        scene.world().showSection(util.select().position(1, 1, 3), Direction.DOWN);
        scene.world().modifyBlock(chamber, state -> state.setValue(WindChamberBlock.WIND_VARIATION, 3), false);
        scene.overlay().showText(60)
            .text("Wind passing through water makes it splash.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(catalyst));
        scene.idle(70);

        scene.world().setBlock(catalyst, Blocks.LAVA.defaultBlockState(), false);
        scene.world().modifyBlock(chamber, state -> state.setValue(WindChamberBlock.WIND_VARIATION, 4), false);
        scene.overlay().showText(60)
            .text("Wind passing through lava makes it blast.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(catalyst));
        scene.idle(70);

        scene.world().setBlock(catalyst, Blocks.FIRE.defaultBlockState(), false);
        scene.world().modifyBlock(chamber, state -> state.setValue(WindChamberBlock.WIND_VARIATION, 5), false);
        scene.overlay().showText(60)
            .text("Wind passing through fire makes it smoke.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(catalyst));
        scene.idle(70);

        scene.world().setBlock(catalyst, Blocks.SOUL_FIRE.defaultBlockState(), false);
        scene.world().modifyBlock(chamber, state -> state.setValue(WindChamberBlock.WIND_VARIATION, 2), false);
        scene.overlay().showText(60)
            .text("Wind passing through soul fire makes it haunt.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(catalyst));
        scene.idle(70);

		scene.overlay().showFilterSlotInput(
    	util.vector().blockSurface(chamber, Direction.WEST)
        	.add(0.1 , 0 , 0 ), 80);

		scene.overlay().showText(80)
    		.text("The filter slot can be used in case two recipes are conflicting.")
    		.attachKeyFrame()
    		.placeNearTarget()
    		.pointAt(util.vector().blockSurface(chamber, Direction.WEST));
		scene.idle(90);

        scene.overlay().showText(80)
            .text("Processing only a few items at once is faster than with a regular fan.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(90);

        scene.world().setBlock(catalyst, Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyBlock(chamber, state -> state.setValue(WindChamberBlock.WIND_VARIATION, 0), false);
        scene.world().hideSection(util.select().position(1, 1, 4), Direction.EAST);
        scene.idle(20);
    }

    public static void interaction(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        scene.title("wind_chamber_interaction", "Using the Wind Centrifuge");
        scene.configureBasePlate(0, 0, 5);

        BlockPos chamber = util.grid().at(1, 1, 1);
        ItemStack leakyBucket = new ItemStack(BuiltInRegistries.ITEM.get(
            ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "leaky_bucket")));

        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().position(1, 0, 1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().position(1, 1, 1), Direction.DOWN);
        scene.idle(15);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 80).rightClick();
        scene.overlay().showText(80)
            .text("Right-clicking with an empty hand takes out the finished results.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(90);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 100).rightClick();
        scene.overlay().showText(100)
            .text("If nothing has been processed yet, it gives back everything that is inside, including the ingredients.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(110);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 80)
            .rightClick()
            .withItem(new ItemStack(Items.WATER_BUCKET));
        scene.overlay().showText(80)
            .text("Buckets and bottles with a fluid pour it into the chamber.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(90);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 100)
            .rightClick()
            .withItem(new ItemStack(Items.BUCKET));
        scene.overlay().showText(100)
            .text("Empty ones take fluid out. Fluid from the results comes first, ingredients only when nothing else is left.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(110);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 70)
            .rightClick()
            .withItem(new ItemStack(Items.GLASS_BOTTLE));
        scene.overlay().showText(70)
            .text("Any container that Create can fill and drain works, including bottles.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(80);

        scene.overlay().showText(80)
            .text("Pipes only fill the ingredient tanks and only drain the result tanks.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(90);

        scene.overlay().showControls(util.vector().topOf(chamber), Pointing.DOWN, 70)
            .rightClick()
            .withItem(leakyBucket);
        scene.overlay().showText(70)
            .text("A leaky bucket drains all fluids and keeps nothing.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(80);

        scene.overlay().showText(90)
            .text("Water puts you out, lava sets you on fire, milk clears your effects and powder snow freezes you.")
            .attachKeyFrame()
            .placeNearTarget()
            .pointAt(util.vector().topOf(chamber));
        scene.idle(100);
    }
}