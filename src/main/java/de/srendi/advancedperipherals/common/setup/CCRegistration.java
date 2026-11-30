package de.srendi.advancedperipherals.common.setup;

import dan200.computercraft.api.peripheral.PeripheralLookup;
import de.srendi.advancedperipherals.common.blocks.base.PeripheralBlockEntity;

public final class CCRegistration {
    private CCRegistration() {
    }

    public static void register() {
        PeripheralLookup.get().registerForBlockEntities(
                (blockEntity, side) -> blockEntity instanceof PeripheralBlockEntity<?> peripheral
                        ? peripheral.createPeripheralCap(side)
                        : null,
                BlockEntityTypes.all());
    }
}
