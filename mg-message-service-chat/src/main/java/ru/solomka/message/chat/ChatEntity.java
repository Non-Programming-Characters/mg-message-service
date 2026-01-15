package ru.solomka.message.chat;

import lombok.*;
import ru.solomka.message.common.Entity;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class ChatEntity implements Entity {

    UUID id;

    UUID ownerId;

    @NonNull List<UUID> members;

    @NonNull ChatType chatType;

    Instant createdAt;
}