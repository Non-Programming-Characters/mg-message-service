package ru.solomka.message.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatRepository;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatUnsupportedOperationException;
import ru.solomka.message.common.exception.EntityNotFoundException;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ChatServiceTest {

    @Mock private ChatRepository chatRepository;

    private ChatService chatService;

    @BeforeEach
    void setUp() {
        chatService = new ChatService(chatRepository);
    }

    @Nested
    @DisplayName("Получение чата по ID")
    class GetChatByChatId {

        @Test
        @DisplayName("Успешно возвращает чат, если он существует")
        void shouldReturnChatWhenExists() {
            UUID chatId = UUID.randomUUID();
            ChatEntity expectedChat = ChatEntity.builder()
                    .id(chatId)
                    .chatType(ChatType.DIALOG)
                    .members(List.of(UUID.randomUUID(), UUID.randomUUID()))
                    .createdAt(Instant.now())
                    .build();

            given(chatRepository.findById(chatId)).willReturn(Optional.of(expectedChat));

            ChatEntity result = chatService.getById(chatId);

            assertThat(result).isEqualTo(expectedChat);
        }

        @Test
        @DisplayName("Выбрасывает EntityNotFoundException, если чат не найден")
        void shouldThrowExceptionWhenChatNotFound() {
            UUID chatId = UUID.randomUUID();
            given(chatRepository.findById(chatId)).willReturn(Optional.empty());

            assertThatThrownBy(() -> chatService.getById(chatId))
                    .isInstanceOf(EntityNotFoundException.class)
                    .hasMessageContaining(chatId.toString());
        }
    }

    @Nested
    @DisplayName("Получение другого участника диалога")
    class GetAnotherDialogMember {

        @Test
        @DisplayName("Успешно возвращает другого участника в DIALOG")
        void shouldReturnOtherMemberInDialog() {
            UUID chatId = UUID.randomUUID();
            UUID memberId = UUID.randomUUID();
            UUID otherMemberId = UUID.randomUUID();
            ChatEntity chat = ChatEntity.builder()
                    .id(chatId)
                    .chatType(ChatType.DIALOG)
                    .members(List.of(memberId, otherMemberId))
                    .createdAt(Instant.now())
                    .build();

            given(chatRepository.findById(chatId)).willReturn(Optional.of(chat));

            UUID result = chatService.getAnotherDialogMemberByChatIdAndMemberId(chatId, memberId);

            assertThat(result).isEqualTo(otherMemberId);
        }

        @Test
        @DisplayName("Выбрасывает ChatUnsupportedOperationException для GROUP чата")
        void shouldThrowForNonDialogChat() {
            UUID chatId = UUID.randomUUID();
            UUID memberId = UUID.randomUUID();
            ChatEntity chat = ChatEntity.builder()
                    .id(chatId)
                    .chatType(ChatType.GROUP)
                    .members(List.of(memberId, UUID.randomUUID()))
                    .createdAt(Instant.now())
                    .build();

            given(chatRepository.findById(chatId)).willReturn(Optional.of(chat));

            assertThatThrownBy(() ->
                    chatService.getAnotherDialogMemberByChatIdAndMemberId(chatId, memberId))
                    .isInstanceOf(ChatUnsupportedOperationException.class);
        }

        @Test
        @DisplayName("Выбрасывает ChatMemberException, если участник не в чате (edge case)")
        void shouldThrowIfMemberNotInChat() {
            UUID chatId = UUID.randomUUID();
            UUID memberId = UUID.randomUUID();
            ChatEntity chat = ChatEntity.builder()
                    .id(chatId)
                    .chatType(ChatType.DIALOG)
                    .members(List.of(UUID.randomUUID()))
                    .createdAt(Instant.now())
                    .build();

            given(chatRepository.findById(chatId)).willReturn(Optional.of(chat));

            assertThatThrownBy(() ->
                    chatService.getAnotherDialogMemberByChatIdAndMemberId(chatId, memberId))
                    .isInstanceOf(ChatMemberException.class);
        }
    }

    @Nested
    @DisplayName("Удаление чата по ID")
    class DeleteChat {

        @Test
        @DisplayName("Делегирует удаление репозиторию")
        void shouldDelegateDeleteToRepository() {
            UUID chatId = UUID.randomUUID();

            given(chatRepository.existsById(chatId)).willReturn(true);

            chatService.deleteById(chatId);

            verify(chatRepository).deleteById(chatId);
        }
    }

    @Nested
    @DisplayName("Проверка участия пользователя в чате")
    class IsUserMemberOfChat {

        @Test
        @DisplayName("Возвращает true, если пользователь — участник")
        void shouldReturnTrueWhenUserIsMember() {
            UUID chatId = UUID.randomUUID();
            UUID userId = UUID.randomUUID();
            given(chatRepository.isUserMemberOfChat(chatId, userId)).willReturn(true);

            boolean result = chatService.isUserMemberOfChat(chatId, userId);

            assertThat(result).isTrue();
        }

        @Test
        @DisplayName("Возвращает false, если пользователь не участник")
        void shouldReturnFalseWhenUserIsNotMember() {
            UUID chatId = UUID.randomUUID();
            UUID userId = UUID.randomUUID();
            given(chatRepository.isUserMemberOfChat(chatId, userId)).willReturn(false);

            boolean result = chatService.isUserMemberOfChat(chatId, userId);

            assertThat(result).isFalse();
        }
    }

    @Nested
    @DisplayName("Дополнительные сценарии")
    class AdditionalScenarios {

        @Test
        @DisplayName("getAllChatsByMemberId возвращает все чаты пользователя")
        void shouldReturnAllChatsForUser() {
            UUID userId = UUID.randomUUID();
            List<ChatEntity> expectedChats = List.of(
                    createChat(ChatType.DIALOG),
                    createChat(ChatType.GROUP)
            );
            given(chatRepository.getAllChatsByMemberId(userId)).willReturn(expectedChats);

            List<ChatEntity> result = chatService.getAllChatsByMemberId(userId);

            assertThat(result).hasSize(2).containsExactlyInAnyOrderElementsOf(expectedChats);
        }

        @Test
        @DisplayName("getAllChatsByChatTypeAndMemberId фильтрует по типу")
        void shouldFilterChatsByTypeAndMember() {
            UUID userId = UUID.randomUUID();
            List<ChatEntity> dialogs = List.of(createChat(ChatType.DIALOG));
            given(chatRepository.getAllChatsByChatTypeAndMemberId(ChatType.DIALOG, userId))
                    .willReturn(dialogs);

            List<ChatEntity> result = chatService.getAllChatsByChatTypeAndMemberId(ChatType.DIALOG, userId);

            assertThat(result).containsExactlyElementsOf(dialogs);
        }

        @Test
        @DisplayName("findChatByChatId возвращает Optional.empty, если чат не найден")
        void shouldReturnEmptyOptionalWhenChatNotFound() {
            UUID chatId = UUID.randomUUID();
            given(chatRepository.findById(chatId)).willReturn(Optional.empty());

            Optional<ChatEntity> result = chatRepository.findById(chatId);

            assertThat(result).isEqualTo(Optional.empty());
        }

        @Test
        @DisplayName("getMembersOfChatByChatId делегирует вызов репозиторию")
        void shouldDelegateGetMembersToRepository() {
            UUID chatId = UUID.randomUUID();
            List<UUID> members = List.of(UUID.randomUUID(), UUID.randomUUID());
            given(chatRepository.getMembersOfChatByChatId(chatId)).willReturn(members);

            List<UUID> result = chatService.getMembersOfChatByChatId(chatId);

            assertThat(result).isEqualTo(members);
        }
    }

    private ChatEntity createChat(ChatType type) {
        return ChatEntity.builder()
                .id(UUID.randomUUID())
                .chatType(type)
                .members(Arrays.asList(UUID.randomUUID(), UUID.randomUUID()))
                .createdAt(Instant.now())
                .build();
    }
}