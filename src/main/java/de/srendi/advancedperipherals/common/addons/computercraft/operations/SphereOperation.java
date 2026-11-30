package de.srendi.advancedperipherals.common.addons.computercraft.operations;

import com.google.common.math.IntMath;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralOperation;

import java.util.HashMap;
import java.util.Map;

public enum SphereOperation implements IPeripheralOperation<SphereOperationContext> {
    SCAN_BLOCKS(2_000, 8, 16, 0.17),
    SCAN_ENTITIES(2_000, 8, 16, 0.17);

    private final int cooldown;
    private final int maxFreeRadius;
    private final int maxCostRadius;
    private final double extraBlockCost;

    SphereOperation(int cooldown, int maxFreeRadius, int maxCostRadius, double extraBlockCost) {
        this.cooldown = cooldown;
        this.maxFreeRadius = maxFreeRadius;
        this.maxCostRadius = maxCostRadius;
        this.extraBlockCost = extraBlockCost;
    }

    @Override
    public int getInitialCooldown() {
        return cooldown;
    }

    @Override
    public int getCooldown(SphereOperationContext context) {
        return cooldown;
    }

    @Override
    public int getCost(SphereOperationContext context) {
        if (context.getRadius() <= maxFreeRadius) {
            return 0;
        }
        int freeBlockCount = IntMath.pow(2 * maxFreeRadius + 1, 3);
        int allBlockCount = IntMath.pow(2 * context.getRadius() + 1, 3);
        return (int) Math.floor((allBlockCount - freeBlockCount) * extraBlockCost);
    }

    public int getMaxFreeRadius() {
        return maxFreeRadius;
    }

    public int getMaxCostRadius() {
        return maxCostRadius;
    }

    @Override
    public Map<String, Object> computerDescription() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", settingsName());
        data.put("type", getClass().getName());
        data.put("cooldown", cooldown);
        data.put("maxFreeRadius", maxFreeRadius);
        data.put("maxCostRadius", maxCostRadius);
        data.put("extraBlockCost", extraBlockCost);
        return data;
    }

    public SphereOperationContext free() {
        return new SphereOperationContext(getMaxFreeRadius());
    }

    public SphereOperationContext cost() {
        return new SphereOperationContext(getMaxCostRadius());
    }
}
