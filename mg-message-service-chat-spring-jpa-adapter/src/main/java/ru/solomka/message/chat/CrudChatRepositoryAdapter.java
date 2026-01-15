package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.BaseCrudRepositoryAdapter;
import ru.solomka.message.common.mapper.Mapper;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CrudChatRepositoryAdapter extends BaseCrudRepositoryAdapter<JpaChatEntity, ChatEntity> implements ChatRepository {

    @NonNull CrudChatRepository crudChatRepository;
    @NonNull Mapper<JpaChatEntity, ChatEntity> mapper;

    public CrudChatRepositoryAdapter(@NonNull CrudChatRepository repository,
                                     @NonNull Mapper<JpaChatEntity, ChatEntity> mapper) {
        super(repository, mapper);

        this.crudChatRepository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<ChatEntity> getAllChatsByChatTypeAndMemberId(ChatType chatType, UUID memberId) {
        return this.crudChatRepository.getAllChatsByChatTypeAndMemberId(chatType, memberId).stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    public List<ChatEntity> getAllChatsByMemberId(UUID memberId) {
        return this.crudChatRepository.getAllChatsByMemberId(memberId).stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    public boolean isUserMemberOfChat(UUID chatId, UUID userId) {
        return this.crudChatRepository.isUserMemberOfChat(chatId, userId);
    }

    @Override
    public List<UUID> getMembersOfChatByChatId(UUID chatId) {
        return this.crudChatRepository.getMembersOfChatByChatId(chatId);
    }
}