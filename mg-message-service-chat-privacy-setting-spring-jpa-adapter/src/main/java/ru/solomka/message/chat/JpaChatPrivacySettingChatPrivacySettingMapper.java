package ru.solomka.message.chat;

import ru.solomka.message.common.mapper.Mapper;

public class JpaChatPrivacySettingChatPrivacySettingMapper implements Mapper<JpaChatPrivacySettingEntity, ChatPrivacySettingEntity> {

    @Override
    public ChatPrivacySettingEntity mapToDomain(JpaChatPrivacySettingEntity infrastructureEntity) {
        return ChatPrivacySettingEntity.builder()
                .id(infrastructureEntity.getId())
                .userId(infrastructureEntity.getUserId())
                .chatId(infrastructureEntity.getChatId())
                .name(infrastructureEntity.getName())
                .hidden(infrastructureEntity.isHidden())
                .isMuted(infrastructureEntity.isMuted())
                .isPinned(infrastructureEntity.isPinned())
                .syncName(infrastructureEntity.isSyncName())
                .createdAt(infrastructureEntity.getCreatedAt())
                .build();
    }

    @Override
    public JpaChatPrivacySettingEntity mapToInfrastructure(ChatPrivacySettingEntity domainEntity) {
        return JpaChatPrivacySettingEntity.builder()
                .id(domainEntity.getId())
                .userId(domainEntity.getUserId())
                .chatId(domainEntity.getChatId())
                .name(domainEntity.getName())
                .hidden(domainEntity.isHidden())
                .isMuted(domainEntity.isMuted())
                .isPinned(domainEntity.isPinned())
                .syncName(domainEntity.isSyncName())
                .createdAt(domainEntity.getCreatedAt())
                .build();
    }
}
