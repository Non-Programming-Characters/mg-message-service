package ru.solomka.message.chat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "chats_privacy")
public class JpaChatPrivacySettingEntity {

    @Id
    @Column(name = "id", nullable = false)
    @NonNull UUID id;

    @Column(name = "user_id", nullable = false)
    @NonNull UUID userId;

    @Column(name = "chat_id", nullable = false)
    @NonNull UUID chatId;

    @Column(name = "name", nullable = false)
    @NonNull String name;

    @Column(name = "hidden", nullable = false)
    boolean hidden;

    @Column(name = "is_muted", nullable = false)
    boolean isMuted;

    @Column(name = "is_pinned", nullable = false)
    boolean isPinned;

    @Column(name = "sync_name", nullable = false)
    boolean syncName;

    @Column(name = "created_at", nullable = false)
    @NonNull Instant createdAt;
}