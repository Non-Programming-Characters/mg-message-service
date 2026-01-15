package ru.solomka.message.spring.configuration.application;

import lombok.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.solomka.message.common.JsonNodeConvertor;
import ru.solomka.message.profile.KafkaProfileJsonNodeConvertorAdapter;
import ru.solomka.message.profile.KafkaProfileNotificationReceiverAdapter;
import ru.solomka.message.profile.ProfileSnapshotService;
import ru.solomka.message.profile.entity.KafkaProfileEntity;

@Configuration
public class KafkaProfileConfiguration {

    @Bean
    KafkaProfileNotificationReceiverAdapter kafkaProfileNotificationReceiverAdapter(@NonNull ProfileSnapshotService profileSnapshotService,
                                                                                    @NonNull JsonNodeConvertor<KafkaProfileEntity> jsonNodeConvertor) {
        return new KafkaProfileNotificationReceiverAdapter(profileSnapshotService, jsonNodeConvertor);
    }

    @Bean
    KafkaProfileJsonNodeConvertorAdapter kafkaProfileJsonNodeConvertorAdapter() {
        return new KafkaProfileJsonNodeConvertorAdapter();
    }
}