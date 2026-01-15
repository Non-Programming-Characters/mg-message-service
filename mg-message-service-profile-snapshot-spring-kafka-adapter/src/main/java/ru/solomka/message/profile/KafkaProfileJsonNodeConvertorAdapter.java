package ru.solomka.message.profile;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.SneakyThrows;
import ru.solomka.message.common.JsonNodeConvertor;
import ru.solomka.message.profile.entity.KafkaProfileEntity;

public class KafkaProfileJsonNodeConvertorAdapter implements JsonNodeConvertor<KafkaProfileEntity> {

    @Override
    @SneakyThrows
    public KafkaProfileEntity convertFromNode(Class<KafkaProfileEntity> clazz, JsonNode node) {
        ObjectMapper objectMapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .registerModule(new JavaTimeModule());

        return objectMapper.treeToValue(node, clazz);
    }
}
