package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.command.DeleteChatCommand;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.chat.exception.ChatUnsupportedOperationException;
import ru.solomka.message.chat.exception.InsufficientPermissionsChatActionException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;
import ru.solomka.message.chat.ChatPrivacySettingService;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DeleteChatCommandHandler implements CommandHandler<DeleteChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatEntity handle(DeleteChatCommand command) {
        if(!profileSnapshotService.existsById(command.getInitiatorId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getInitiatorId()));

        if(!chatService.isUserMemberOfChat(command.getChatId(), command.getInitiatorId()))
            throw new ChatMemberException("The user with id '%s' is not a member of chat with id '%s'"
                    .formatted(command.getInitiatorId(), command.getChatId()));

        if(!chatService.existsById(command.getChatId()))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        ChatEntity chatEntity = chatService.getById(command.getChatId());

        if(chatEntity.getChatType() == ChatType.DIALOG)
            throw new ChatUnsupportedOperationException("Impossible to delete this type of chat");

        if(chatEntity.getOwnerId() != command.getInitiatorId())
            throw new InsufficientPermissionsChatActionException("Insufficient permissions to perform this action");

        chatEntity = chatService.deleteById(chatEntity.getId());
        chatPrivacySettingService.deleteChatPrivacySettingsByChatId(chatEntity.getId());

        return chatEntity;
    }
}