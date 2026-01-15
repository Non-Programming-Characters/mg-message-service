package ru.solomka.message.profile.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@Builder
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor(force = true, access = AccessLevel.PROTECTED)
public class KafkaProfileEntity {

    @NonNull UUID id;

    @NonNull String userTag;

    @NonNull String firstName;

    @NonNull String lastName;

    @NonNull String email;

    @NonNull Instant createdAt;
}
