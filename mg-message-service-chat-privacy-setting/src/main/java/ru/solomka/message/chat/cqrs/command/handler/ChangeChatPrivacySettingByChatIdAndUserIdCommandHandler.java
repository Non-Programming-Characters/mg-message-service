package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.chat.ChatPrivacySettingEntity;
import ru.solomka.message.chat.ChatPrivacySettingService;
import ru.solomka.message.chat.cqrs.command.ChangeChatPrivacySettingByChatIdAndUserIdCommand;


@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChangeChatPrivacySettingByChatIdAndUserIdCommandHandler implements CommandHandler<ChangeChatPrivacySettingByChatIdAndUserIdCommand, ChatPrivacySettingEntity> {

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatPrivacySettingEntity handle(ChangeChatPrivacySettingByChatIdAndUserIdCommand command) {
        ChatPrivacySettingEntity chatPrivacySettingEntity = chatPrivacySettingService.getChatPrivacySettingsByUserIdAndChatId(
                command.getUserId(), command.getChatId()
        );

        if(command.getIsMuted() == null && command.getIsHidden() == null && command.getIsPinned() == null && command.getSyncName() == null)
            return chatPrivacySettingEntity;

        chatPrivacySettingEntity.setMuted(command.getIsMuted() == null ? chatPrivacySettingEntity.isMuted() : command.getIsMuted());
        chatPrivacySettingEntity.setPinned(command.getIsPinned() == null ? chatPrivacySettingEntity.isPinned() : command.getIsPinned());
        chatPrivacySettingEntity.setHidden(command.getIsHidden() == null ? chatPrivacySettingEntity.isHidden() : command.getIsHidden());
        chatPrivacySettingEntity.setSyncName(command.getSyncName() == null ? chatPrivacySettingEntity.isSyncName() : command.getSyncName());

        return chatPrivacySettingService.update(chatPrivacySettingEntity);
    }
}