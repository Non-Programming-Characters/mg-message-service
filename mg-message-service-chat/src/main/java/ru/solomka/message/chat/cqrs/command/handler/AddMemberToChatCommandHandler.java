package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.command.AddMemberToChatCommand;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.chat.exception.InsufficientPermissionsChatActionException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;
import ru.solomka.message.chat.ChatPrivacySettingEntity;
import ru.solomka.message.chat.ChatPrivacySettingService;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AddMemberToChatCommandHandler implements CommandHandler<AddMemberToChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatEntity handle(AddMemberToChatCommand command) {
        if(!profileSnapshotService.existsById(command.getUserId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getUserId()));

        if(chatService.isUserMemberOfChat(command.getChatId(), command.getUserId()))
            throw new ChatMemberException("User with id '%s' is already a participant".formatted(command.getUserId()));

        if(!chatService.existsById(command.getChatId()))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        ChatEntity chatEntity = chatService.getById(command.getChatId());

        List<UUID> members = chatEntity.getMembers();
        members.add(command.getUserId());

        if(chatEntity.getChatType() == ChatType.GROUP && chatEntity.getOwnerId() != command.getInitiatorId())
            throw new InsufficientPermissionsChatActionException("Insufficient permissions to perform this action");

        String chatName = chatEntity.getChatType() == ChatType.DIALOG
                ? String.join(" ", members.stream()
                        .map(member -> profileSnapshotService.getById(member).getUserTag()).toList())
                        .substring(0, 50)
                : chatPrivacySettingService.getChatPrivacySettingsByUserIdAndChatId(chatEntity.getOwnerId(), command.getChatId()).getName();

        ChatPrivacySettingEntity chatPrivacySettingEntity = ChatPrivacySettingEntity.builder()
                .userId(command.getUserId())
                .chatId(command.getChatId())
                .name(chatName)
                .hidden(false)
                .isMuted(false)
                .isPinned(false)
                .syncName(true)
                .build();

        chatPrivacySettingService.create(chatPrivacySettingEntity);

        if(chatEntity.getChatType() == ChatType.DIALOG) {
            return chatService.create(ChatEntity.builder()
                    .ownerId(command.getInitiatorId())
                    .members(members)
                    .chatType(ChatType.GROUP)
                    .build()
            );
        }

        return chatService.update(chatEntity);
    }
}