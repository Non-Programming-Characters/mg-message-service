package ru.solomka.message.message;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.BaseCrudRepositoryAdapter;
import ru.solomka.message.common.mapper.Mapper;

import java.util.List;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CrudMessageRepositoryAdapter extends BaseCrudRepositoryAdapter<JpaMessageEntity, MessageEntity> implements MessageRepository {

    @NonNull CrudMessageRepository crudMessageRepository;
    @NonNull Mapper<JpaMessageEntity, MessageEntity> mapper;

    public CrudMessageRepositoryAdapter(@NonNull CrudMessageRepository repository,
                                        @NonNull Mapper<JpaMessageEntity, MessageEntity> mapper) {
        super(repository, mapper);
        this.crudMessageRepository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<MessageEntity> getMessagesByChatId(UUID chatId) {
        return this.crudMessageRepository.getMessagesByChatId(chatId).stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    public List<MessageEntity> getMessagesByChatIdAndSenderId(UUID chatId, UUID senderId) {
        return this.crudMessageRepository.getMessagesByChatIdAndSenderId(chatId, senderId).stream()
                .map(mapper::mapToDomain)
                .toList();
    }
}