package ru.solomka.message.chat.cqrs.query;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatType;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GetAllChatsByChatTypeAndMemberIdQuery {

    @NonNull UUID initiatorId;

    @NonNull ChatType chatType;
}