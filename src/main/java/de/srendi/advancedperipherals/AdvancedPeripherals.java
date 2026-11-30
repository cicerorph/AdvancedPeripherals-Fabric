package de.srendi.advancedperipherals;

import de.srendi.advancedperipherals.common.configuration.APConfig;
import de.srendi.advancedperipherals.common.events.Events;
import de.srendi.advancedperipherals.common.setup.Registration;
import de.srendi.advancedperipherals.common.util.ServerHolder;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdvancedPeripherals implements ModInitializer {

    public static final String MOD_ID = "advancedperipherals";
    public static final String NAME = "Advanced Peripherals";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    @Override
    public void onInitialize() {
        LOGGER.info("Advanced Peripherals Fabric says hello!");
        ServerHolder.register();
        Events.register();
        Registration.init();
    }

    public static Identifier getRL(String resource) {
        return Identifier.fromNamespaceAndPath(MOD_ID, resource);
    }

    public static void debug(String message) {
        if (APConfig.GENERAL_CONFIG.enableDebugMode.get()) {
            LOGGER.info("[DEBUG] {}", message);
        }
    }

    public static void debug(String message, Throwable throwable) {
        if (APConfig.GENERAL_CONFIG.enableDebugMode.get()) {
            LOGGER.error("[DEBUG] {}", message, throwable);
        }
    }
}
