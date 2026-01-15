package ru.solomka.message.chat.cqrs.query.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.query.GetAllChatsByChatTypeAndMemberIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetAllChatsByChatTypeAndMemberIdQueryHandler implements CommandHandler<GetAllChatsByChatTypeAndMemberIdQuery, List<ChatEntity>> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @Override
    public List<ChatEntity> handle(GetAllChatsByChatTypeAndMemberIdQuery command) {
        if (!profileSnapshotService.existsById(command.getInitiatorId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getInitiatorId()));

        return chatService.getAllChatsByChatTypeAndMemberId(command.getChatType(), command.getInitiatorId());
    }
}