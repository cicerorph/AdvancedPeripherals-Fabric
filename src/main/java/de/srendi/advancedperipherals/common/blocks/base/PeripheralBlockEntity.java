package de.srendi.advancedperipherals.common.blocks.base;

import dan200.computercraft.api.peripheral.IComputerAccess;
import dan200.computercraft.api.peripheral.IPeripheral;
import de.srendi.advancedperipherals.lib.peripherals.BasePeripheral;
import de.srendi.advancedperipherals.lib.peripherals.DisabledPeripheral;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralTileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.Optional;

public abstract class PeripheralBlockEntity<T extends BasePeripheral<?>> extends BlockEntity implements IPeripheralTileEntity {

    private static final String PERIPHERAL_SETTINGS_KEY = "peripheralSettings";

    protected CompoundTag peripheralSettings = new CompoundTag();
    @Nullable
    private IPeripheral peripheral;

    protected PeripheralBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Nullable
    public IPeripheral createPeripheralCap(@Nullable Direction side) {
        if (peripheral == null) {
            peripheral = createPeripheralDisable();
        }
        return peripheral;
    }

    @NotNull
    protected abstract T createPeripheral();

    protected IPeripheral createPeripheralDisable() {
        T created = createPeripheral();
        return created.isEnabled() ? created : new DisabledPeripheral(created);
    }

    public Iterable<IComputerAccess> getConnectedComputers() {
        return getPeripheralOptional().map(BasePeripheral::getConnectedComputers).orElse(Collections.emptyList());
    }

    @Nullable
    @SuppressWarnings("unchecked")
    public T getPeripheral() {
        IPeripheral current = createPeripheralCap(null);
        if (current == null || current instanceof DisabledPeripheral) {
            return null;
        }
        return (T) current;
    }

    public Optional<T> getPeripheralOptional() {
        return Optional.ofNullable(getPeripheral());
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        output.store(PERIPHERAL_SETTINGS_KEY, CompoundTag.CODEC, peripheralSettings);
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        peripheralSettings = input.read(PERIPHERAL_SETTINGS_KEY, CompoundTag.CODEC).orElseGet(CompoundTag::new);
    }

    @Override
    public CompoundTag getPeripheralSettings() {
        return peripheralSettings;
    }

    @Override
    public void markSettingsChanged() {
        setChanged();
    }
}
