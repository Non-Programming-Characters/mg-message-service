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
public class AddMemberToChatCommand {

    @NonNull UUID chatId;

    @NonNull UUID initiatorId;

    @NonNull UUID userId;
}