package ru.solomka.message.chat;

import ru.solomka.message.common.mapper.Mapper;

public class JpaChatEntityChatEntityMapper implements Mapper<JpaChatEntity, ChatEntity> {

    @Override
    public ChatEntity mapToDomain(JpaChatEntity infrastructureEntity) {
        return ChatEntity.builder()
                .id(infrastructureEntity.getId())
                .ownerId(infrastructureEntity.getOwnerId())
                .members(infrastructureEntity.getMembers())
                .chatType(infrastructureEntity.getChatType())
                .createdAt(infrastructureEntity.getCreatedAt())
                .build();
    }

    @Override
    public JpaChatEntity mapToInfrastructure(ChatEntity domainEntity) {
        return JpaChatEntity.builder()
                .id(domainEntity.getId())
                .ownerId(domainEntity.getOwnerId())
                .members(domainEntity.getMembers())
                .chatType(domainEntity.getChatType())
                .createdAt(domainEntity.getCreatedAt())
                .build();
    }
}