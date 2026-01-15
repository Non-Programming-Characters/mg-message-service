package ru.solomka.message.spring.configuration.application;

import lombok.NonNull;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import ru.solomka.message.common.mapper.Mapper;
import ru.solomka.message.message.*;
import ru.solomka.message.message.cqrs.handler.GetMessagesHistoryByChatIdQueryHandler;

@Configuration
@EnableJpaRepositories(basePackageClasses = CrudMessageRepositoryAdapter.class)
@EntityScan(basePackageClasses = JpaMessageEntity.class)
public class MessageConfiguration {

    @Bean
    MessageService messageService(@NonNull MessageRepository messageRepository) {
        return new MessageService(messageRepository);
    }

    @Bean
    CrudMessageRepositoryAdapter crudMessageRepositoryAdapter(@NonNull CrudMessageRepository crudMessageRepository,
                                                              @NonNull Mapper<JpaMessageEntity, MessageEntity> mapper) {
        return new CrudMessageRepositoryAdapter(crudMessageRepository, mapper);
    }

    @Bean
    JpaMessageEntityMessageEntityMapper jpaMessageEntityMessageEntityMapper() {
        return new JpaMessageEntityMessageEntityMapper();
    }

    @Bean
    GetMessagesHistoryByChatIdQueryHandler getMessagesHistoryByChatIdQueryHandler(@NonNull MessageService messageService) {
        return new GetMessagesHistoryByChatIdQueryHandler(messageService);
    }
}