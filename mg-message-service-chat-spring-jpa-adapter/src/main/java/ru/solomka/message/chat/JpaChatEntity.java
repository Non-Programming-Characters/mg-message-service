package ru.solomka.message.chat;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "chats")
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class JpaChatEntity {

    @Id
    @Column(name = "id", nullable = false)
    @NonNull UUID id;

    @Column(name = "owner_id")
    UUID ownerId;

    @ElementCollection
    @CollectionTable(
            name = "chat_members",
            joinColumns = @JoinColumn(name = "chat_id")
    )
    @Column(name = "user_id", nullable = false)
    @NonNull List<UUID> members;

    @Column(name = "chat_type", nullable = false)
    @Enumerated(EnumType.STRING)
    @NonNull ChatType chatType;

    @Column(name = "created_at", nullable = false)
    @NonNull Instant createdAt;
}
