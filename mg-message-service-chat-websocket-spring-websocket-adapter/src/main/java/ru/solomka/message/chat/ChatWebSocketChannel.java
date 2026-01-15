package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import ru.solomka.message.chat.entity.MessageWebSocketEntity;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.message.MessageEntity;
import ru.solomka.message.message.MessageService;
import ru.solomka.message.message.MessageStatus;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatWebSocketChannel implements WebSocketChannel {

    @NonNull ChatService chatService;

    @NonNull MessageService messageService;

    @NonNull SimpMessagingTemplate messagingTemplate;

    @Override
    public void sendTo(UUID chatId, UUID senderId, String content) {
        if(!chatService.existsById(chatId))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(chatId));

        if (!chatService.isUserMemberOfChat(chatId, senderId))
            throw new ChatMemberException("User '%s' is not a member of the chat and not have permissions to post messages to the topic"
                    .formatted(senderId));

        MessageEntity message = MessageEntity.builder()
                .chatId(chatId)
                .senderId(senderId)
                .content(content)
                .status(MessageStatus.DELIVERED).build();

        messageService.create(message);

        List<UUID> members = chatService.getMembersOfChatByChatId(chatId);
        for (UUID memberId : members) {
            if (!memberId.equals(senderId)) {
                String destination = "/api/v1/message/topic/users/" + memberId + "/messages";
                messagingTemplate.convertAndSend(destination, new MessageWebSocketEntity(chatId, senderId, content));
            }
        }
    }
}