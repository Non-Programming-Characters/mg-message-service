package ru.solomka.message.message;

import ru.solomka.message.common.EntityRepository;

import java.util.List;
import java.util.UUID;

public interface MessageRepository extends EntityRepository<MessageEntity> {

    List<MessageEntity> getMessagesByChatId(UUID chatId);

    List<MessageEntity> getMessagesByChatIdAndSenderId(UUID chatId, UUID senderId);
}