package ru.solomka.message.message;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "messages")
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Builder
@ToString
@Getter
@Setter
public class JpaMessageEntity {

    @Id
    @Column(name = "id", nullable = false)
    @NonNull UUID id;

    @Column(name = "sender_id", nullable = false)
    @NonNull UUID senderId;

    @Column(name = "chat_id", nullable = false)
    @NonNull UUID chatId;

    @Column(name = "content", nullable = false)
    @NonNull String content;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    @NonNull MessageStatus status;

    @Column(name = "created_at", nullable = false)
    @NonNull Instant createdAt;
}
