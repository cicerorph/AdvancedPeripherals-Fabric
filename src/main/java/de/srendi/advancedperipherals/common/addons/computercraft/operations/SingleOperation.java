package de.srendi.advancedperipherals.common.addons.computercraft.operations;

import de.srendi.advancedperipherals.lib.peripherals.IPeripheralOperation;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public enum SingleOperation implements IPeripheralOperation<SingleOperationContext> {
    DIG(1000, 1),
    USE_ON_BLOCK(5000, 1),
    SUCK(1000, 1),
    USE_ON_ANIMAL(2500, 10),
    CAPTURE_ANIMAL(50_000, 100),
    WARP(1000, DistancePolicy.IGNORED, CountPolicy.MULTIPLY, 1, DistancePolicy.SQRT, CountPolicy.MULTIPLY),
    ACCURE_PLACE(1000, DistancePolicy.IGNORED, CountPolicy.MULTIPLY, 1, DistancePolicy.LINEAR, CountPolicy.MULTIPLY);

    private final int cooldown;
    private final DistancePolicy distanceCooldownPolicy;
    private final CountPolicy countCooldownPolicy;
    private final int cost;
    private final DistancePolicy distanceCostPolicy;
    private final CountPolicy countCostPolicy;

    SingleOperation(int cooldown, DistancePolicy distanceCooldownPolicy, CountPolicy countCooldownPolicy, int cost,
                    DistancePolicy distanceCostPolicy, CountPolicy countCostPolicy) {
        this.cooldown = cooldown;
        this.cost = cost;
        this.distanceCooldownPolicy = distanceCooldownPolicy;
        this.countCooldownPolicy = countCooldownPolicy;
        this.distanceCostPolicy = distanceCostPolicy;
        this.countCostPolicy = countCostPolicy;
    }

    SingleOperation(int cooldown, int cost) {
        this(cooldown, DistancePolicy.IGNORED, CountPolicy.MULTIPLY, cost, DistancePolicy.IGNORED, CountPolicy.MULTIPLY);
    }

    @Override
    public int getInitialCooldown() {
        return cooldown * countCooldownPolicy.getFactor(5) * distanceCooldownPolicy.getFactor(2);
    }

    @Override
    public int getCooldown(SingleOperationContext context) {
        return cooldown * countCooldownPolicy.getFactor(context.getCount())
                * distanceCooldownPolicy.getFactor(context.getDistance());
    }

    @Override
    public int getCost(SingleOperationContext context) {
        return cost * countCostPolicy.getFactor(context.getCount())
                * distanceCostPolicy.getFactor(context.getDistance());
    }

    @Override
    public Map<String, Object> computerDescription() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", settingsName());
        data.put("type", getClass().getName());
        data.put("baseCooldown", cooldown);
        data.put("baseCost", cost);
        data.put("distanceCooldownPolicy", distanceCooldownPolicy.name().toLowerCase());
        data.put("countCooldownPolicy", countCooldownPolicy.name().toLowerCase());
        data.put("distanceCostPolicy", distanceCostPolicy.name().toLowerCase());
        data.put("countCostPolicy", countCostPolicy.name().toLowerCase());
        return data;
    }

    public enum DistancePolicy {
        IGNORED(d -> 1),
        LINEAR(d -> d),
        SQRT(d -> (int) Math.sqrt(d));

        private final Function<Integer, Integer> factorFunction;

        DistancePolicy(Function<Integer, Integer> factorFunction) {
            this.factorFunction = factorFunction;
        }

        public int getFactor(int distance) {
            return factorFunction.apply(distance);
        }
    }

    public enum CountPolicy {
        MULTIPLY(c -> c);

        private final Function<Integer, Integer> factorFunction;

        CountPolicy(Function<Integer, Integer> factorFunction) {
            this.factorFunction = factorFunction;
        }

        public int getFactor(int count) {
            return factorFunction.apply(count);
        }
    }
}
