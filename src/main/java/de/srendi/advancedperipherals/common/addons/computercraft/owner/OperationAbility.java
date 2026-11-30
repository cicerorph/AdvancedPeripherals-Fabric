package de.srendi.advancedperipherals.common.addons.computercraft.owner;

import dan200.computercraft.api.lua.LuaException;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.lua.MethodResult;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralCheck;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralFunction;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralOperation;
import de.srendi.advancedperipherals.lib.peripherals.IPeripheralPlugin;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class OperationAbility implements IOwnerAbility, IPeripheralPlugin {

    private static final String COOLDOWNS_TAG = "cooldowns";

    private final Map<String, IPeripheralOperation<?>> allowedOperations = new HashMap<>();
    private final IPeripheralOwner owner;

    public OperationAbility(IPeripheralOwner owner) {
        this.owner = owner;
    }

    protected void setCooldown(@NotNull IPeripheralOperation<?> operation, int cooldown) {
        if (cooldown <= 0) {
            return;
        }
        CompoundTag settings = owner.getNbtStorage();
        CompoundTag cooldowns = settings.getCompoundOrEmpty(COOLDOWNS_TAG);
        cooldowns.putLong(operation.settingsName(), System.currentTimeMillis() + cooldown);
        settings.put(COOLDOWNS_TAG, cooldowns);
        owner.markSettingsChanged();
    }

    protected int getCooldown(@NotNull IPeripheralOperation<?> operation) {
        CompoundTag settings = owner.getNbtStorage();
        if (!settings.contains(COOLDOWNS_TAG)) {
            return 0;
        }
        CompoundTag cooldowns = settings.getCompoundOrEmpty(COOLDOWNS_TAG);
        if (!cooldowns.contains(operation.settingsName())) {
            return 0;
        }
        return (int) Math.max(0, cooldowns.getLongOr(operation.settingsName(), 0L) - System.currentTimeMillis());
    }

    public void registerOperation(@NotNull IPeripheralOperation<?> operation) {
        allowedOperations.put(operation.settingsName(), operation);
    }

    public <T> @NotNull MethodResult performOperation(IPeripheralOperation<T> operation, T context,
                                                      @Nullable IPeripheralCheck<T> check,
                                                      IPeripheralFunction<T, MethodResult> method,
                                                      @Nullable Consumer<T> successCallback,
                                                      @Nullable BiConsumer<MethodResult, FailReason> failCallback) throws LuaException {
        if (isOnCooldown(operation)) {
            MethodResult result = MethodResult.of(null, String.format("%s is on cooldown", operation.settingsName()));
            if (failCallback != null) {
                failCallback.accept(result, FailReason.COOLDOWN);
            }
            return result;
        }
        if (check != null) {
            MethodResult checkResult = check.check(context);
            if (checkResult != null) {
                if (failCallback != null) {
                    failCallback.accept(checkResult, FailReason.CHECK_FAILED);
                }
                return checkResult;
            }
        }

        MethodResult result = method.apply(context);
        if (successCallback != null) {
            successCallback.accept(context);
        }
        setCooldown(operation, operation.getCooldown(context));
        return result;
    }

    public int getCurrentCooldown(IPeripheralOperation<?> operation) {
        return getCooldown(operation);
    }

    public boolean isOnCooldown(IPeripheralOperation<?> operation) {
        return getCurrentCooldown(operation) > 0;
    }

    @Override
    public void collectConfiguration(Map<String, Object> dict) {
        for (IPeripheralOperation<?> operation : allowedOperations.values()) {
            dict.put(operation.settingsName(), operation.computerDescription());
        }
    }

    @LuaFunction(mainThread = true)
    public final MethodResult getOperationCooldown(String name) {
        IPeripheralOperation<?> operation = allowedOperations.get(name);
        if (operation == null) {
            return MethodResult.of(null, "Cannot find this operation");
        }
        return MethodResult.of(getCurrentCooldown(operation));
    }

    public enum FailReason {
        COOLDOWN, NOT_ENOUGH_FUEL, CHECK_FAILED
    }
}
