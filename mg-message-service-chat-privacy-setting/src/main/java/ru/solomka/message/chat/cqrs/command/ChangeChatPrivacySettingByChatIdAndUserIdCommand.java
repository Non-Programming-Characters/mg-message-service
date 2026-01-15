package ru.solomka.message.chat.cqrs.command;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChangeChatPrivacySettingByChatIdAndUserIdCommand {

    @NonNull UUID userId;

    @NonNull UUID chatId;

    Boolean isHidden;

    Boolean isMuted;

    Boolean isPinned;

    Boolean syncName;
}