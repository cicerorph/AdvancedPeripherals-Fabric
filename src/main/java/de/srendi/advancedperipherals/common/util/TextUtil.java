package de.srendi.advancedperipherals.common.util;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ComponentSerialization;
import org.jetbrains.annotations.Nullable;

/** Helpers for the component JSON format used by the Chat Box. */
public final class TextUtil {
    private TextUtil() {
    }

    @Nullable
    public static MutableComponent fromJson(String json) {
        try {
            return ComponentSerialization.CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(json))
                    .result()
                    .map(Component::copy)
                    .orElse(null);
        } catch (RuntimeException exception) {
            return null;
        }
    }
}
