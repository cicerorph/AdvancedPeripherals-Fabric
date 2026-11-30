package de.srendi.advancedperipherals.common.addons.computercraft.operations;

import de.srendi.advancedperipherals.lib.peripherals.IPeripheralOperation;

import java.util.HashMap;
import java.util.Map;

public enum SimpleFreeOperation implements IPeripheralOperation<Object> {
    CHAT_MESSAGE(100);

    private final int cooldown;

    SimpleFreeOperation(int cooldown) {
        this.cooldown = cooldown;
    }

    @Override
    public int getInitialCooldown() {
        return cooldown;
    }

    @Override
    public int getCooldown(Object context) {
        return cooldown;
    }

    @Override
    public int getCost(Object context) {
        return 0;
    }

    @Override
    public Map<String, Object> computerDescription() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", settingsName());
        data.put("type", getClass().getSimpleName());
        data.put("cooldown", cooldown);
        return data;
    }
}
