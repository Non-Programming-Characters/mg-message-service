package ru.solomka.message.chat.cqrs.query.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.query.GetChatByChatIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetChatByChatIdQueryHandler implements CommandHandler<GetChatByChatIdQuery, ChatEntity> {

    @NonNull ChatService chatService;

    @Override
    public ChatEntity handle(GetChatByChatIdQuery command) {
        return chatService.getById(command.getChatId());
    }
}