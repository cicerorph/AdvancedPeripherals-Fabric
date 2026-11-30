package de.srendi.advancedperipherals.common.addons.computercraft.owner;

import de.srendi.advancedperipherals.common.blocks.base.BaseBlock;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralTileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class BlockEntityPeripheralOwner<T extends BlockEntity & IPeripheralTileEntity> extends BasePeripheralOwner {

    public final T tileEntity;

    public BlockEntityPeripheralOwner(T tileEntity) {
        this.tileEntity = tileEntity;
    }

    @Nullable
    @Override
    public String getCustomName() {
        if (tileEntity instanceof Nameable nameable) {
            Component name = nameable.getCustomName();
            if (name != null) {
                return name.getString();
            }
        }
        return null;
    }

    @NotNull
    @Override
    public Level getLevel() {
        return Objects.requireNonNull(tileEntity.getLevel());
    }

    @NotNull
    @Override
    public BlockPos getPos() {
        return tileEntity.getBlockPos();
    }

    @NotNull
    @Override
    public Direction getFacing() {
        return tileEntity.getBlockState().getValue(BaseBlock.ORIENTATION).front();
    }

    @NotNull
    @Override
    public FrontAndTop getOrientation() {
        return tileEntity.getBlockState().getValue(BaseBlock.ORIENTATION);
    }

    @Nullable
    @Override
    public Player getOwner() {
        return null;
    }

    @Override
    public CompoundTag getNbtStorage() {
        return tileEntity.getPeripheralSettings();
    }

    @Override
    public void markSettingsChanged() {
        tileEntity.markSettingsChanged();
    }
}
