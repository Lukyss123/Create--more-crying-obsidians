package net.mcreator.createmorecryingobsidian.block.entity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.data.ModelProperty;

import java.util.HashMap;
import java.util.Map;

public class CamoKineticBlockEntity extends KineticBlockEntity {

    public static final ModelProperty<BlockState> CAMO_PROPERTY = new ModelProperty<>();
    public static final ModelProperty<Integer> CAMO_ROTATION_PROPERTY = new ModelProperty<>();

    // dočasná paměť pro přenos mezi bloky na serveru
    private record Stash(ItemStack camouflage, int rotation, boolean canBe) {}
    private static final Map<GlobalPos, Stash> STASH = new HashMap<>();

    // dočasná paměť na klientu (proti probliknutí)
    private record ClientStash(ItemStack camouflage, int rotation, long time) {}
    private static final Map<GlobalPos, ClientStash> CLIENT_STASH = new HashMap<>();

    public static void stash(Level level, BlockPos pos, CamoKineticBlockEntity from) {
        STASH.put(GlobalPos.of(level.dimension(), pos.immutable()),
            new Stash(from.camouflage.copy(), from.camoRotation, from.canBeCamouflaged()));
    }

    private boolean canBeCamouflaged = false;
    private ItemStack camouflage = ItemStack.EMPTY;
    private int camoRotation = 0;

    public CamoKineticBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void remove() {
        if (level != null && level.isClientSide && !camouflage.isEmpty()) {
            CLIENT_STASH.put(GlobalPos.of(level.dimension(), worldPosition.immutable()),
                new ClientStash(camouflage.copy(), camoRotation, level.getGameTime()));
        }
        super.remove();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (level == null)
            return;

        GlobalPos key = GlobalPos.of(level.dimension(), worldPosition.immutable());

        if (!level.isClientSide) {
            Stash s = STASH.remove(key);
            if (s != null) {
                camouflage = s.camouflage();
                camoRotation = s.rotation();
                if (s.canBe())
                    getPersistentData().putBoolean("canBeCamouflaged", true);
                setChanged();
                sendData();
            }
        } else {
            ClientStash s = CLIENT_STASH.remove(key);
            if (s != null && level.getGameTime() - s.time() <= 3 && camouflage.isEmpty()) {
                camouflage = s.camouflage();
                camoRotation = s.rotation();
                requestModelDataUpdate();
            }
        }
    }

    public boolean canBeCamouflaged() {
        return canBeCamouflaged
            || getPersistentData().getBoolean("canBeCamouflaged")
            || getPersistentData().getBoolean("CanBeCamouflaged");
    }

    public ItemStack getCamouflage() {
        return camouflage;
    }

    public void setCamouflage(ItemStack stack) {
        this.camouflage = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        this.camoRotation = 0;
        setChanged();
        sendData();
    }

    public void rotateCamouflage() {
        this.camoRotation = (this.camoRotation + 1) % 60;
        setChanged();
        sendData();
    }

    @Override
    public ModelData getModelData() {
        if (camouflage.isEmpty() || !(camouflage.getItem() instanceof BlockItem blockItem))
            return ModelData.EMPTY;
        return ModelData.builder()
            .with(CAMO_PROPERTY, blockItem.getBlock().defaultBlockState())
            .with(CAMO_ROTATION_PROPERTY, camoRotation)
            .build();
    }

    @Override
    protected void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        compound.putBoolean("CanBeCamouflaged", canBeCamouflaged);
        compound.putInt("CamouflageRotation", camoRotation);
        if (!camouflage.isEmpty())
            compound.put("CamouflageItem", camouflage.save(registries));
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound, registries, clientPacket);
        canBeCamouflaged = compound.getBoolean("CanBeCamouflaged");
        camoRotation = compound.getInt("CamouflageRotation");
        if (compound.contains("CamouflageItem"))
            camouflage = ItemStack.parse(registries, compound.getCompound("CamouflageItem")).orElse(ItemStack.EMPTY);
        else
            camouflage = ItemStack.EMPTY;

        if (clientPacket && level != null) {
            requestModelDataUpdate();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 16);
        }
    }
}