package de.srendi.advancedperipherals.common.events;

import com.google.common.collect.EvictingQueue;
import de.srendi.advancedperipherals.common.util.Pair;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Consumer;

public final class Events {

    private static final int CHAT_QUEUE_MAX_SIZE = 50;
    private static final int PLAYER_QUEUE_MAX_SIZE = 50;

    private static final EvictingQueue<Pair<Long, ChatMessageObject>> MESSAGE_QUEUE = EvictingQueue.create(CHAT_QUEUE_MAX_SIZE);
    private static final EvictingQueue<Pair<Long, PlayerMessageObject>> PLAYER_MESSAGE_QUEUE = EvictingQueue.create(PLAYER_QUEUE_MAX_SIZE);

    private static long lastChatMessageID = 0;
    private static long lastPlayerMessageID = 0;

    private Events() {
    }

    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                putPlayerMessage("playerJoin", handler.player, "", ""));

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                putPlayerMessage("playerLeave", handler.player, handler.player.level().dimension().identifier().toString(), ""));

        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) ->
                putPlayerMessage("playerChangedDimension", player,
                        origin.dimension().identifier().toString(), destination.dimension().identifier().toString()));

        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, params) -> {
            if (sender == null) {
                return;
            }
            putChatMessage(new ChatMessageObject(sender.getName().getString(), message.signedContent(),
                    sender.getUUID().toString(), false));
        });
    }

    private static void putPlayerMessage(String eventName, ServerPlayer player, String fromDimension, String toDimension) {
        putPlayerMessage(new PlayerMessageObject(eventName, player.getName().getString(), fromDimension, toDimension));
    }

    public static synchronized void putChatMessage(ChatMessageObject message) {
        MESSAGE_QUEUE.add(Pair.of(++lastChatMessageID, message));
    }

    public static synchronized void putPlayerMessage(PlayerMessageObject message) {
        PLAYER_MESSAGE_QUEUE.add(Pair.of(++lastPlayerMessageID, message));
    }

    public static synchronized long traverseChatMessages(long lastConsumedMessage, Consumer<ChatMessageObject> consumer) {
        for (Pair<Long, ChatMessageObject> message : MESSAGE_QUEUE) {
            if (message.getLeft() <= lastConsumedMessage) {
                continue;
            }
            consumer.accept(message.getRight());
            lastConsumedMessage = message.getLeft();
        }
        return lastConsumedMessage;
    }

    public static synchronized long traversePlayerMessages(long lastConsumedMessage, Consumer<PlayerMessageObject> consumer) {
        for (Pair<Long, PlayerMessageObject> message : PLAYER_MESSAGE_QUEUE) {
            if (message.getLeft() <= lastConsumedMessage) {
                continue;
            }
            consumer.accept(message.getRight());
            lastConsumedMessage = message.getLeft();
        }
        return lastConsumedMessage;
    }

    public static synchronized long getLastChatMessageID() {
        return lastChatMessageID;
    }

    public static synchronized long getLastPlayerMessageID() {
        return lastPlayerMessageID;
    }

    public record ChatMessageObject(String username, String message, String uuid, boolean isHidden) {
    }

    public record PlayerMessageObject(String eventName, String playerName, String fromDimension, String toDimension) {
    }
}
