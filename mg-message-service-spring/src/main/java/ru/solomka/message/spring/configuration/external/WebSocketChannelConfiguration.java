package ru.solomka.message.spring.configuration.external;

import jakarta.annotation.Nonnull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatWebSocketChannel;
import ru.solomka.message.message.MessageService;

@Configuration
public class WebSocketChannelConfiguration {

    @Bean
    ChatWebSocketChannel messageWebSocketChannel(@Nonnull ChatService chatService,
                                                 @Nonnull MessageService messageService,
                                                 @Nonnull SimpMessagingTemplate simpMessagingTemplate) {
        return new ChatWebSocketChannel(chatService, messageService, simpMessagingTemplate);
    }
}