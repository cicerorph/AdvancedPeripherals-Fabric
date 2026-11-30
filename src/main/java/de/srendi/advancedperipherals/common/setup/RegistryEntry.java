package de.srendi.advancedperipherals.common.setup;

import java.util.Objects;

/** A tiny lazy holder used by the Fabric registration code. */
public final class RegistryEntry<T> {
    private T value;

    public T get() {
        return Objects.requireNonNull(value, "Registry entry has not been initialised yet");
    }

    public void set(T value) {
        this.value = value;
    }

    public boolean isPresent() {
        return value != null;
    }
}
