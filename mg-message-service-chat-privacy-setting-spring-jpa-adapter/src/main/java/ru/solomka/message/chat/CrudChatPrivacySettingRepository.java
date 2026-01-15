package ru.solomka.message.chat;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.solomka.message.common.BaseCrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CrudChatPrivacySettingRepository extends BaseCrudRepository<JpaChatPrivacySettingEntity> {

    @Query("select jcpse from JpaChatPrivacySettingEntity jcpse where jcpse.userId = :userId and jcpse.chatId = :userID")
    Optional<JpaChatPrivacySettingEntity> getChatPrivacySettingsByChatIdAndUserId(UUID userId, UUID chatId);

    @Query("select jcpse from JpaChatPrivacySettingEntity jcpse where jcpse.chatId = :chatId")
    List<JpaChatPrivacySettingEntity> getAllChatPrivacySettingsByChatId(UUID chatId);

    @Query("select jcpse from JpaChatPrivacySettingEntity jcpse where jcpse.userId = :userId and jcpse.name like :name")
    List<JpaChatPrivacySettingEntity> getAllChatPrivacySettingsByUserIdAndContainsName(UUID userId, String name);

    @Modifying
    @Query("delete from JpaChatPrivacySettingEntity jcpse where jcpse.chatId = :chatId")
    void deleteChatPrivacySettingsByChatId(UUID chatId);

    @Modifying
    @Query("delete from JpaChatPrivacySettingEntity jcpse where jcpse.chatId = :chatId and jcpse.userId = :userId")
    void deleteChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId);
}