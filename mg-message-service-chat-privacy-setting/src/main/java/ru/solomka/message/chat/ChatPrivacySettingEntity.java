package ru.solomka.message.chat;

import lombok.*;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.Entity;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatPrivacySettingEntity implements Entity {

    UUID id;

    @NonNull UUID userId;

    @NonNull UUID chatId;

    @NonNull String name;

    boolean hidden;

    boolean isMuted;

    boolean isPinned;

    boolean syncName;

    Instant createdAt;
}