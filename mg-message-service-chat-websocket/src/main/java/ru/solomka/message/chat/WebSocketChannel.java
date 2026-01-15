package ru.solomka.message.chat;

import java.util.UUID;

public interface WebSocketChannel {

    void sendTo(UUID chatId, UUID senderId, String content);
}