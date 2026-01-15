package ru.solomka.message.chat;

import ru.solomka.message.common.EntityRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChatPrivacySettingRepository extends EntityRepository<ChatPrivacySettingEntity> {

    Optional<ChatPrivacySettingEntity> findChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId);

    void deleteChatPrivacySettingsByChatId(UUID chatId);

    List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByUserIdAndContainsName(UUID userId, String name);

    List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByChatId(UUID chatId);

    void deleteChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId);
}
