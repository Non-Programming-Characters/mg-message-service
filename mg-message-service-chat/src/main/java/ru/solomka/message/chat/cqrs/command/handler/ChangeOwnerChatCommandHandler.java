package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.cqrs.command.ChangeOwnerChatCommand;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.chat.exception.ChatUnsupportedOperationException;
import ru.solomka.message.chat.exception.InsufficientPermissionsChatActionException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChangeOwnerChatCommandHandler implements CommandHandler<ChangeOwnerChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @Override
    public ChatEntity handle(ChangeOwnerChatCommand command) {
        if (!profileSnapshotService.existsById(command.getUserId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getUserId()));

        if (!chatService.isUserMemberOfChat(command.getChatId(), command.getUserId()))
            throw new ChatMemberException("The user with id '%s' is not a member of chat with id '%s'"
                    .formatted(command.getUserId(), command.getChatId()));

        if (!chatService.isUserMemberOfChat(command.getChatId(), command.getInitiatorId()))
            throw new ChatMemberException("The user with id '%s' is not a member of chat with id '%s'"
                    .formatted(command.getInitiatorId(), command.getChatId()));

        if (!chatService.existsById(command.getChatId()))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        ChatEntity chatEntity = chatService.getById(command.getChatId());

        if (chatEntity.getOwnerId() != command.getInitiatorId())
            throw new InsufficientPermissionsChatActionException("Insufficient permissions to perform this action");

        if (chatEntity.getOwnerId() == command.getUserId())
            throw new ChatUnsupportedOperationException("Impossible to set this user as the chat owner");

        chatEntity.setOwnerId(command.getUserId());

        return chatService.update(chatEntity);
    }
}