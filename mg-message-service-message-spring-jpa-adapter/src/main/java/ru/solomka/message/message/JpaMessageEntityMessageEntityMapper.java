package ru.solomka.message.message;

import ru.solomka.message.common.mapper.Mapper;

public class JpaMessageEntityMessageEntityMapper implements Mapper<JpaMessageEntity, MessageEntity> {

    @Override
    public MessageEntity mapToDomain(JpaMessageEntity infrastructureEntity) {
        return MessageEntity.builder()
                .id(infrastructureEntity.getId())
                .senderId(infrastructureEntity.getSenderId())
                .chatId(infrastructureEntity.getChatId())
                .content(infrastructureEntity.getContent())
                .status(infrastructureEntity.getStatus())
                .createdAt(infrastructureEntity.getCreatedAt())
                .build();
    }

    @Override
    public JpaMessageEntity mapToInfrastructure(MessageEntity domainEntity) {
        return JpaMessageEntity.builder()
                .id(domainEntity.getId())
                .senderId(domainEntity.getSenderId())
                .chatId(domainEntity.getChatId())
                .content(domainEntity.getContent())
                .status(domainEntity.getStatus())
                .createdAt(domainEntity.getCreatedAt())
                .build();
    }
}