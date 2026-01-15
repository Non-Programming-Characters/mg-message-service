package ru.solomka.message.chat.cqrs.query.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.cqrs.query.GetChatPrivacySettingByUserIdAndChatIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.chat.ChatPrivacySettingEntity;
import ru.solomka.message.chat.ChatPrivacySettingService;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetChatPrivacySettingByChatIdAndUserIdQueryHandler implements CommandHandler<GetChatPrivacySettingByUserIdAndChatIdQuery, ChatPrivacySettingEntity> {

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatPrivacySettingEntity handle(GetChatPrivacySettingByUserIdAndChatIdQuery command) {
        return chatPrivacySettingService.getChatPrivacySettingsByUserIdAndChatId(command.getUserId(), command.getChatId());
    }
}
