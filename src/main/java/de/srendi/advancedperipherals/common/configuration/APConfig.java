package de.srendi.advancedperipherals.common.configuration;

import java.util.function.Supplier;

/**
 * Small, dependency-free configuration for the Fabric port.
 *
 * <p>The original mod exposed these values through NeoForge's TOML config system.  Keeping the
 * same field names (and returning suppliers) means the peripheral code can stay close to the
 * upstream implementation while the Fabric build remains self contained.</p>
 */
public final class APConfig {

    public static final GeneralConfig GENERAL_CONFIG = new GeneralConfig();
    public static final PeripheralsConfig PERIPHERALS_CONFIG = new PeripheralsConfig();

    private APConfig() {
    }

    public static final class GeneralConfig {
        public final Supplier<Boolean> enableDebugMode = () -> false;
    }

    public static final class PeripheralsConfig {
        // Player detector
        public final Supplier<Integer> playerDetMaxRange = () -> -1;
        public final Supplier<Boolean> playerSpy = () -> true;
        public final Supplier<Boolean> showSpectators = () -> true;
        public final Supplier<Boolean> morePlayerInformation = () -> true;
        public final Supplier<Boolean> enablePlayerDetector = () -> true;
        public final Supplier<Boolean> playerDetMultiDimensional = () -> true;
        public final Supplier<Boolean> playerSpyRandError = () -> false;
        public final Supplier<Integer> playerSpyRandErrorAmount = () -> 1000;
        public final Supplier<Integer> playerSpyPreciseMaxRange = () -> 100;

        // Energy detector (kept for API compatibility; the block is not part of the core port)
        public final Supplier<Integer> energyDetectorMaxFlow = () -> Integer.MAX_VALUE;
        public final Supplier<Boolean> enableEnergyDetector = () -> true;

        // NBT storage
        public final Supplier<Integer> nbtStorageMaxSize = () -> 1_048_576;
        public final Supplier<Boolean> enableNBTStorage = () -> true;

        // Chat box
        public final Supplier<Boolean> enableChatBox = () -> true;
        public final Supplier<String> defaultChatBoxPrefix = () -> "AP";
        public final Supplier<Integer> chatBoxMaxRange = () -> -1;
        public final Supplier<Integer> chatBoxMessageSize = () -> 1024;
        public final Supplier<Boolean> chatBoxMultiDimensional = () -> true;

        // Environment detector
        public final Supplier<Boolean> enableEnvironmentDetector = () -> true;

        // Block reader
        public final Supplier<Boolean> enableBlockReader = () -> true;

        // Geo scanner
        public final Supplier<Boolean> enableGeoScanner = () -> true;

        // Powered peripherals
        public final Supplier<Boolean> enablePoweredPeripherals = () -> false;
        public final Supplier<Integer> poweredPeripheralMaxEnergyStorage = () -> 100_000_000;
    }
}
