package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.command.EditChatCommand;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatNotFoundException;
import ru.solomka.message.chat.exception.InsufficientPermissionsChatActionException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.chat.ChatPrivacySettingEntity;
import ru.solomka.message.chat.ChatPrivacySettingService;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class EditChatCommandHandler implements CommandHandler<EditChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatEntity handle(EditChatCommand command) {
        if(command.getName().isEmpty())
            throw new IllegalArgumentException("Chat name must not be empty");

        if(!chatService.existsById(command.getChatId()))
            throw new ChatNotFoundException("Chat with id '%s' not found".formatted(command.getChatId()));

        if(!chatService.isUserMemberOfChat(command.getChatId(), command.getInitiatorId()))
            throw new ChatMemberException("Impossible to make changes because the user is not a member of the chat '%s'"
                    .formatted(command.getChatId()));

        ChatEntity chatEntity = chatService.getById(command.getChatId());

        if(chatEntity.getChatType() == ChatType.DIALOG) {
            ChatPrivacySettingEntity chatPrivacySettingEntity = chatPrivacySettingService.getChatPrivacySettingsByUserIdAndChatId(
                            command.getInitiatorId(), command.getChatId()
            );
            chatPrivacySettingEntity.setName(command.getName());

            chatPrivacySettingService.update(chatPrivacySettingEntity);
        }

        if (chatEntity.getOwnerId() != command.getInitiatorId())
            throw new InsufficientPermissionsChatActionException("Insufficient permissions to perform this action");

        chatPrivacySettingService.getAllChatPrivacySettingsByChatId(chatEntity.getId()).stream()
                .filter(ChatPrivacySettingEntity::isSyncName)
                .forEach(chat -> {
                    chat.setName(command.getName());
                    chatPrivacySettingService.update(chat);
                });

        return chatEntity;
    }
}