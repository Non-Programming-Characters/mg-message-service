package ru.solomka.message.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.message.MessageEntity;
import ru.solomka.message.message.MessageRepository;
import ru.solomka.message.message.MessageService;
import ru.solomka.message.message.MessageStatus;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock private MessageRepository messageRepository;

    private MessageService messageService;

    @BeforeEach
    void setUp() {
        messageService = new MessageService(messageRepository);
    }

    @Nested
    @DisplayName("Получение сообщения по ID")
    class GetById {

        @Test
        @DisplayName("Успешно возвращает сообщение, если оно существует")
        void shouldReturnMessageWhenExists() {
            UUID messageId = UUID.randomUUID();
            MessageEntity expectedMessage = MessageEntity.builder()
                    .id(messageId)
                    .chatId(UUID.randomUUID())
                    .senderId(UUID.randomUUID())
                    .content("Hello")
                    .status(MessageStatus.SENT)
                    .createdAt(Instant.now())
                    .build();

            given(messageRepository.findById(messageId)).willReturn(Optional.of(expectedMessage));

            MessageEntity result = messageService.getById(messageId);

            assertThat(result).isEqualTo(expectedMessage);
        }

        @Test
        @DisplayName("Выбрасывает EntityNotFoundException, если сообщение не найдено")
        void shouldThrowWhenMessageNotFound() {
            UUID messageId = UUID.randomUUID();
            given(messageRepository.findById(messageId)).willReturn(Optional.empty());

            assertThatThrownBy(() -> messageService.getById(messageId))
                    .isInstanceOf(EntityNotFoundException.class)
                    .hasMessageContaining(messageId.toString());
        }
    }

    @Nested
    @DisplayName("Удаление сообщения по ID")
    class DeleteById {

        @Test
        @DisplayName("Делегирует удаление репозиторию после проверки существования")
        void shouldDeleteMessageWhenExists() {
            UUID messageId = UUID.randomUUID();

            given(messageRepository.existsById(messageId)).willReturn(true);

            messageService.deleteById(messageId);

            verify(messageRepository).deleteById(messageId);
        }

        @Test
        @DisplayName("Выбрасывает EntityNotFoundException при попытке удалить несуществующее сообщение")
        void shouldThrowWhenDeletingNonExistentMessage() {
            UUID messageId = UUID.randomUUID();
            given(messageRepository.existsById(messageId)).willReturn(false);

            assertThatThrownBy(() -> messageService.deleteById(messageId))
                    .isInstanceOf(EntityNotFoundException.class)
                    .hasMessageContaining(messageId.toString());
        }
    }

    @Nested
    @DisplayName("Получение сообщений по chatId")
    class GetMessagesByChatId {

        @Test
        @DisplayName("Возвращает список сообщений для заданного chatId")
        void shouldReturnMessagesByChatId() {
            UUID chatId = UUID.randomUUID();
            List<MessageEntity> expectedMessages = List.of(
                    createMessage(chatId, UUID.randomUUID()),
                    createMessage(chatId, UUID.randomUUID())
            );

            given(messageRepository.getMessagesByChatId(chatId)).willReturn(expectedMessages);

            List<MessageEntity> result = messageService.getMessagesByChatId(chatId);

            assertThat(result).hasSize(2).containsExactlyInAnyOrderElementsOf(expectedMessages);
        }

        @Test
        @DisplayName("Возвращает пустой список, если сообщений нет")
        void shouldReturnEmptyListWhenNoMessages() {
            UUID chatId = UUID.randomUUID();
            given(messageRepository.getMessagesByChatId(chatId)).willReturn(List.of());

            List<MessageEntity> result = messageService.getMessagesByChatId(chatId);

            assertThat(result).isEmpty();
        }
    }

    @Nested
    @DisplayName("Получение сообщений по chatId и senderId")
    class GetMessagesByChatIdAndSenderId {

        @Test
        @DisplayName("Возвращает сообщения для заданной пары chatId и senderId")
        void shouldReturnFilteredMessages() {
            UUID chatId = UUID.randomUUID();
            UUID senderId = UUID.randomUUID();
            List<MessageEntity> expectedMessages = List.of(
                    createMessage(chatId, senderId),
                    createMessage(chatId, senderId)
            );

            given(messageRepository.getMessagesByChatIdAndSenderId(chatId, senderId))
                    .willReturn(expectedMessages);

            List<MessageEntity> result = messageService.getMessagesByChatIdAndSenderId(chatId, senderId);

            assertThat(result).containsExactlyInAnyOrderElementsOf(expectedMessages);
        }

        @Test
        @DisplayName("Возвращает пустой список, если сообщений от отправителя в чате нет")
        void shouldReturnEmptyListWhenNoMatchingMessages() {
            UUID chatId = UUID.randomUUID();
            UUID senderId = UUID.randomUUID();
            given(messageRepository.getMessagesByChatIdAndSenderId(chatId, senderId))
                    .willReturn(List.of());

            List<MessageEntity> result = messageService.getMessagesByChatIdAndSenderId(chatId, senderId);

            assertThat(result).isEmpty();
        }
    }

    private MessageEntity createMessage(UUID chatId, UUID senderId) {
        return MessageEntity.builder()
                .id(UUID.randomUUID())
                .chatId(chatId)
                .senderId(senderId)
                .content("Test message")
                .status(MessageStatus.SENT)
                .createdAt(Instant.now())
                .build();
    }
}
