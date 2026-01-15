package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import org.springframework.transaction.annotation.Transactional;
import ru.solomka.message.common.BaseCrudRepositoryAdapter;
import ru.solomka.message.common.mapper.Mapper;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CrudChatPrivacySettingRepositoryAdapter extends BaseCrudRepositoryAdapter<JpaChatPrivacySettingEntity, ChatPrivacySettingEntity> implements  ChatPrivacySettingRepository {

    @NonNull CrudChatPrivacySettingRepository crudChatPrivacySettingRepository;

    @NonNull Mapper<JpaChatPrivacySettingEntity, ChatPrivacySettingEntity> mapper;

    public CrudChatPrivacySettingRepositoryAdapter(@NonNull CrudChatPrivacySettingRepository repository,
                                                   @NonNull Mapper<JpaChatPrivacySettingEntity, ChatPrivacySettingEntity> mapper) {
        super(repository, mapper);
        this.crudChatPrivacySettingRepository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<ChatPrivacySettingEntity> findChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId) {
        return this.crudChatPrivacySettingRepository.getChatPrivacySettingsByChatIdAndUserId(userId, chatId)
                .map(mapper::mapToDomain);
    }

    @Override
    @Transactional
    public void deleteChatPrivacySettingsByChatId(UUID chatId) {
        this.crudChatPrivacySettingRepository.deleteChatPrivacySettingsByChatId(chatId);
    }

    @Override
    public List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByUserIdAndContainsName(UUID userId, String name) {
        return this.crudChatPrivacySettingRepository.getAllChatPrivacySettingsByUserIdAndContainsName(userId, name).stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    public List<ChatPrivacySettingEntity> getAllChatPrivacySettingsByChatId(UUID chatId) {
        return this.crudChatPrivacySettingRepository.getAllChatPrivacySettingsByChatId(chatId).stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    @Transactional
    public void deleteChatPrivacySettingsByUserIdAndChatId(UUID userId, UUID chatId) {
        this.crudChatPrivacySettingRepository.deleteChatPrivacySettingsByUserIdAndChatId(userId, chatId);
    }
}