package ru.solomka.message.message;

import lombok.*;
import ru.solomka.message.common.Entity;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Builder
@ToString
public class MessageEntity implements Entity {

    UUID id;

    @NonNull UUID senderId;

    @NonNull UUID chatId;

    @NonNull String content;

    @NonNull MessageStatus status;

    Instant createdAt;
}