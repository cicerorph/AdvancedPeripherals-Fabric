package de.srendi.advancedperipherals.common.addons.computercraft.owner;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralOperation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

public interface IPeripheralOwner {

    @Nullable
    String getCustomName();

    @NotNull
    Level getLevel();

    @NotNull
    BlockPos getPos();

    @NotNull
    Direction getFacing();

    @NotNull
    FrontAndTop getOrientation();

    @Nullable
    Player getOwner();

    CompoundTag getNbtStorage();

    void markSettingsChanged();

    <T extends IOwnerAbility> void attachAbility(PeripheralOwnerAbility<T> ability, T abilityImplementation);

    @Nullable
    <T extends IOwnerAbility> T getAbility(PeripheralOwnerAbility<T> ability);

    Collection<IOwnerAbility> getAbilities();

    default void attachOperation(IPeripheralOperation<?>... operations) {
        OperationAbility operationAbility = new OperationAbility(this);
        attachAbility(PeripheralOwnerAbility.OPERATION, operationAbility);
        for (IPeripheralOperation<?> operation : operations) {
            operationAbility.registerOperation(operation);
        }
    }

    default void attachOperation(Collection<IPeripheralOperation<?>> operations) {
        OperationAbility operationAbility = new OperationAbility(this);
        attachAbility(PeripheralOwnerAbility.OPERATION, operationAbility);
        for (IPeripheralOperation<?> operation : operations) {
            operationAbility.registerOperation(operation);
        }
    }
}
