package ru.solomka.message.profile;

import lombok.*;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.Entity;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProfileSnapshotEntity implements Entity {

    UUID id;

    @NonNull String userTag;

    @NonNull String firstName;

    @NonNull String lastName;

    @NonNull String email;

    Instant createdAt;
}