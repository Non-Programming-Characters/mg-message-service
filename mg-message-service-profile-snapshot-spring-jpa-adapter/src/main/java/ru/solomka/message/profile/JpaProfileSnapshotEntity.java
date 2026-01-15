package ru.solomka.message.profile;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "profiles_snapshot")
@AllArgsConstructor
@NoArgsConstructor(force = true)
@ToString
@Builder
@Getter
@Setter
public class JpaProfileSnapshotEntity {

    @Id
    @Column(name = "id", nullable = false)
    @NonNull UUID id;

    @Column(name = "user_tag", nullable = false)
    @NonNull String userTag;

    @Column(name = "first_name", nullable = false)
    @NonNull String firstName;

    @Column(name = "last_name", nullable = false)
    @NonNull String lastName;

    @Column(name = "email", nullable = false)
    @NonNull String email;

    @Column(name = "created_at", nullable = false)
    @NonNull Instant createdAt;
}