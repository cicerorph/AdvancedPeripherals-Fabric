package de.srendi.advancedperipherals.common.util;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;

/** Holds the active integrated/dedicated server for the few APIs that need it. */
public final class ServerHolder {
    @Nullable
    private static volatile MinecraftServer server;

    private ServerHolder() {
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTING.register(server -> ServerHolder.server = server);
        ServerLifecycleEvents.SERVER_STARTED.register(server -> ServerHolder.server = server);
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> ServerHolder.server = null);
    }

    @Nullable
    public static MinecraftServer getServer() {
        return server;
    }
}
