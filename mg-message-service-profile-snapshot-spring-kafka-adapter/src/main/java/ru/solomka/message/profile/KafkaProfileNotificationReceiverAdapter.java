package ru.solomka.message.profile;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import ru.solomka.message.common.JsonNodeConvertor;
import ru.solomka.message.profile.entity.KafkaProfileEntity;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class KafkaProfileNotificationReceiverAdapter {

    @NonNull ProfileSnapshotService profileSnapshotService;

    @NonNull JsonNodeConvertor<KafkaProfileEntity> kafkaProfileEntityJsonNodeConvertor;

    @KafkaListener(topics = KafkaProfileNotificationTopicPoints.CREATE_PROFILE_EVENT_TOPIC)
    public ProfileSnapshotEntity receiveUserCreate(@Payload JsonNode payload,
                                           @Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key,
                                           @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                           @Header(KafkaHeaders.RECEIVED_TIMESTAMP) long ts) {

        KafkaProfileEntity kafkaProfileEntity = kafkaProfileEntityJsonNodeConvertor.convertFromNode(KafkaProfileEntity.class, payload);
        return profileSnapshotService.create(
                ProfileSnapshotEntity.builder()
                        .id(kafkaProfileEntity.getId())
                        .userTag(kafkaProfileEntity.getUserTag())
                        .firstName(kafkaProfileEntity.getFirstName())
                        .lastName(kafkaProfileEntity.getLastName())
                        .email(kafkaProfileEntity.getEmail())
                        .createdAt(kafkaProfileEntity.getCreatedAt())
                        .build()
        );
    }

    @KafkaListener(topics = KafkaProfileNotificationTopicPoints.UPDATE_PROFILE_EVENT_TOPIC)
    public ProfileSnapshotEntity receiveUserUpdate(@Payload JsonNode payload,
                                           @Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key,
                                           @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                           @Header(KafkaHeaders.RECEIVED_TIMESTAMP) long ts) {
        KafkaProfileEntity kafkaProfileEntity = kafkaProfileEntityJsonNodeConvertor.convertFromNode(KafkaProfileEntity.class, payload);
        ProfileSnapshotEntity profileSnapshotEntity = profileSnapshotService.getById(kafkaProfileEntity.getId());
        profileSnapshotEntity.setEmail(kafkaProfileEntity.getEmail());
        return profileSnapshotService.update(profileSnapshotEntity);
    }

    @KafkaListener(topics = KafkaProfileNotificationTopicPoints.DELETE_PROFILE_EVENT_TOPIC)
    public ProfileSnapshotEntity receiveUserDelete(@Payload JsonNode payload,
                                           @Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key,
                                           @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                           @Header(KafkaHeaders.RECEIVED_TIMESTAMP) long ts) {
        KafkaProfileEntity kafkaProfileEntity = kafkaProfileEntityJsonNodeConvertor.convertFromNode(KafkaProfileEntity.class, payload);
        return profileSnapshotService.deleteById(kafkaProfileEntity.getId());
    }
}