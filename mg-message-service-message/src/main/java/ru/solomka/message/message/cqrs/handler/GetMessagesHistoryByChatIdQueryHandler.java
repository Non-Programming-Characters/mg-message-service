package ru.solomka.message.message.cqrs.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.message.MessageEntity;
import ru.solomka.message.message.MessageService;
import ru.solomka.message.message.cqrs.GetMessagesHistoryByChatIdQuery;

import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetMessagesHistoryByChatIdQueryHandler implements CommandHandler<GetMessagesHistoryByChatIdQuery, List<MessageEntity>> {

    @NonNull MessageService messageService;

    @Override
    public List<MessageEntity> handle(GetMessagesHistoryByChatIdQuery command) {
        return messageService.getMessagesByChatId(command.getChatId());
    }
}