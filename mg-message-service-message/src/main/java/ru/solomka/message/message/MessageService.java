package ru.solomka.message.message;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.EntityService;

import java.util.List;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MessageService extends EntityService<MessageEntity> {

    @NonNull MessageRepository messageRepository;

    public MessageService(@NonNull MessageRepository repository) {
        super(repository);
        this.messageRepository = repository;
    }

    public List<MessageEntity> getMessagesByChatId(UUID chatId) {
        return this.messageRepository.getMessagesByChatId(chatId);
    }

    public List<MessageEntity> getMessagesByChatIdAndSenderId(UUID chatId, UUID senderId) {
        return this.messageRepository.getMessagesByChatIdAndSenderId(chatId, senderId);
    }
}