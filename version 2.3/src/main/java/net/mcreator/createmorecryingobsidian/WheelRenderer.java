package net.mcreator.createmorecryingobsidian.custom;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;

public class WheelRenderer extends KineticBlockEntityRenderer<KineticBlockEntity> {
    public WheelRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected SuperByteBuffer getRotatedModel(KineticBlockEntity be, BlockState state) {
        SuperByteBuffer buffer = CachedBuffers.partial(WheelModel.WHEEL, state);
        return buffer;
    }
}