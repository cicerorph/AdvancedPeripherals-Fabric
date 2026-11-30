package de.srendi.advancedperipherals.common.setup;

public final class Registration {
    private Registration() {
    }

    public static void init() {
        Blocks.register();
        BlockEntityTypes.register();
        CreativeTabs.register();
        CCRegistration.register();
    }
}
