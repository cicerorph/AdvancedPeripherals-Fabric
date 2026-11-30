package de.srendi.advancedperipherals.lib.peripherals;

import dan200.computercraft.api.peripheral.IPeripheral;
import dan200.computercraft.shared.computer.core.ServerContext;
import de.srendi.advancedperipherals.common.util.ServerHolder;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public interface IPeripheralPlugin {
    default List<BoundMethod> getMethods() {
        if (ServerHolder.getServer() == null) {
            return Collections.emptyList();
        }
        return ServerContext.get(ServerHolder.getServer()).peripheralMethods().getSelfMethods(this).entrySet().stream()
                .map(entry -> new BoundMethod(this, entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    default @Nullable IPeripheralOperation<?>[] getOperations() {
        return null;
    }

    default boolean isSuitable(IPeripheral peripheral) {
        return true;
    }
}
