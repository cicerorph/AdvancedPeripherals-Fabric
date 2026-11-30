package de.srendi.advancedperipherals.lib.peripherals;

import java.util.Locale;
import java.util.Map;

public interface IPeripheralOperation<T> {
    int getInitialCooldown();

    int getCooldown(T context);

    int getCost(T context);

    Map<String, Object> computerDescription();

    default String settingsName() {
        return toString().toLowerCase(Locale.ROOT);
    }
}
