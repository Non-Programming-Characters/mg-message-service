package ru.solomka.message.chat.cqrs.query.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.query.GetAllChatsByMemberIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetAllChatsByMemberIdQueryHandler implements CommandHandler<GetAllChatsByMemberIdQuery, List<ChatEntity>> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @Override
    public List<ChatEntity> handle(GetAllChatsByMemberIdQuery command) {
        if(!profileSnapshotService.existsById(command.getUserId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getUserId()));

        return this.chatService.getAllChatsByMemberId(command.getUserId());
    }
}