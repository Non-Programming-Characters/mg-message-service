package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.EntityService;
import ru.solomka.message.common.exception.EntityNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatPrivacySettingService extends EntityService<ChatPrivacySettingEntity> {

    @NonNull ChatPrivacySettingRepository repository;

    public ChatPrivacySettingService(@NonNull ChatPrivacySettingRepository repository) {
        super(repository);
        this.repository = repository;
    }

    public ChatPrivacySettingEntity getChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId) {
        return this.repository.findChatPrivacySettingsByUserIdAndChatId(userId, chatId)
                .orElseThrow(() -> new EntityNotFoundException("Chat privacy settings for chat with id '%s' not found"
                        .formatted(chatId)));
    }

    public List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByChatId(UUID chatId) {
        return this.repository.getAllChatPrivacySettingsByChatId(chatId);
    }

    public void deleteChatPrivacySettingsByChatId(UUID chatId) {
        this.repository.deleteChatPrivacySettingsByChatId(chatId);
    }

    public void deleteChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId) {
        this.repository.deleteChatPrivacySettingsByUserIdAndChatId(userId, chatId);
    }

    public List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByUserIdAndContainsName(UUID userId, String name) {
        return this.repository.getAllChatPrivacySettingsByUserIdAndContainsName(userId, name);
    }

    public Optional<ChatPrivacySettingEntity> findChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId) {
        return this.repository.findChatPrivacySettingsByUserIdAndChatId(userId, chatId);
    }
}