package ru.solomka.message.chat.cqrs.query.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.cqrs.query.GetChatHistoryByChatIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.message.MessageEntity;
import ru.solomka.message.message.MessageService;

import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetChatHistoryByChatIdQueryHandler implements CommandHandler<GetChatHistoryByChatIdQuery, List<MessageEntity>> {

    @NonNull ChatService chatService;
    @NonNull MessageService messageService;

    @Override
    public List<MessageEntity> handle(GetChatHistoryByChatIdQuery command) {
        if(!chatService.existsById(command.getChatId()))
            throw new EntityNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        return messageService.getMessagesByChatId(command.getChatId());
    }
}