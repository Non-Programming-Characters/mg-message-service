package ru.solomka.message.spring.configuration.application;

import lombok.NonNull;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import ru.solomka.message.chat.*;
import ru.solomka.message.chat.cqrs.query.handler.*;
import ru.solomka.message.common.mapper.Mapper;
import ru.solomka.message.profile.ProfileSnapshotService;

@Configuration
@EnableJpaRepositories(basePackageClasses = CrudChatRepository.class)
@EntityScan(basePackageClasses = JpaChatEntity.class)
public class ChatConfiguration {

    @Bean
    ChatService chatService(@NonNull ChatRepository chatRepository) {
        return new ChatService(chatRepository);
    }

    @Bean
    CrudChatRepositoryAdapter crudChatRepositoryAdapter(@NonNull CrudChatRepository crudChatRepository,
                                                        @NonNull Mapper<JpaChatEntity, ChatEntity> mapper) {
        return new CrudChatRepositoryAdapter(crudChatRepository, mapper);
    }

    @Bean
    JpaChatEntityChatEntityMapper jpaChatEntityChatEntityMapper() {
        return new JpaChatEntityChatEntityMapper();
    }


    @Bean
    GetChatByChatIdQueryHandler getChatByChatIdQueryHandler(@NonNull ChatService chatService) {
        return new GetChatByChatIdQueryHandler(chatService);
    }

    @Bean
    GetAllChatsByChatTypeAndMemberIdQueryHandler getAllChatsByChatTypeAndMemberIdQueryHandler(@NonNull ChatService chatService,
                                                                                              @NonNull ProfileSnapshotService profileSnapshotService) {
        return new GetAllChatsByChatTypeAndMemberIdQueryHandler(chatService, profileSnapshotService);
    }

    @Bean
    GetAllChatsByMemberIdQueryHandler getAllChatsByMemberIdQueryHandler(@NonNull ChatService chatService,
                                                                        @NonNull ProfileSnapshotService profileSnapshotService) {
        return new GetAllChatsByMemberIdQueryHandler(chatService, profileSnapshotService);
    }
}