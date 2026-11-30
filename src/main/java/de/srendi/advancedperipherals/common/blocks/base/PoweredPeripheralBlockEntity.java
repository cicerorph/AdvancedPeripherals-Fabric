package de.srendi.advancedperipherals.common.blocks.base;

public abstract class PoweredPeripheralBlockEntity<T extends de.srendi.advancedperipherals.lib.peripherals.BasePeripheral<?>>
        extends PeripheralBlockEntity<T> {

    protected PoweredPeripheralBlockEntity(net.minecraft.world.level.block.entity.BlockEntityType<?> type,
                                           net.minecraft.core.BlockPos pos,
                                           net.minecraft.world.level.block.state.BlockState state) {
        super(type, pos, state);
    }
}
