package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.command.RemoveMemberFromChatCommand;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.chat.exception.ChatUnsupportedOperationException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;
import ru.solomka.message.chat.ChatPrivacySettingService;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RemoveMemberFromChatCommandHandler implements CommandHandler<RemoveMemberFromChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatEntity handle(RemoveMemberFromChatCommand command) {
        if(!profileSnapshotService.existsById(command.getUserId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getUserId()));

        if(!chatService.isUserMemberOfChat(command.getChatId(), command.getUserId()))
            throw new ChatMemberException("The user with id '%s' is not a member of chat with id '%s'"
                    .formatted(command.getUserId(), command.getChatId()));

        if(!chatService.existsById(command.getChatId()))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        ChatEntity chatEntity = chatService.getById(command.getChatId());

        if(chatEntity.getChatType() == ChatType.DIALOG)
            throw new ChatUnsupportedOperationException("Unable to perform the operation with this type of chat");

        if(chatEntity.getOwnerId() == command.getUserId())
            throw new ChatUnsupportedOperationException("Impossible to remove the chat owner");

        List<UUID> members = chatEntity.getMembers();
        members.remove(command.getUserId());

        chatEntity.setMembers(members);

        chatPrivacySettingService.deleteChatPrivacySettingsByUserIdAndChatId(command.getUserId(), command.getChatId());

        return chatService.update(chatEntity);
    }
}