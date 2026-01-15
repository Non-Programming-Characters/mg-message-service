package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.chat.exception.ChatUnsupportedOperationException;
import ru.solomka.message.common.EntityService;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatService extends EntityService<ChatEntity> {

    @NonNull ChatRepository chatRepository;

    public ChatService(@NonNull ChatRepository repository) {
        super(repository);
        this.chatRepository = repository;
    }

    public UUID getAnotherDialogMemberByChatIdAndMemberId(UUID chatId, UUID memberId) {
        ChatEntity chatEntity = this.getById(chatId);

        if(chatEntity.getChatType() != ChatType.DIALOG)
            throw new ChatUnsupportedOperationException("Cannot perform operation with this chat type");

        if(!chatEntity.getMembers().contains(memberId))
            throw new ChatMemberException("The user with id '%s' is not a member of chat with id '%s'"
                    .formatted(memberId, chatId));

        return chatEntity.getMembers().stream()
                .filter(id -> !id.equals(memberId))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Dialog chat must have exactly two members, but only one found for chat: " + chatId
                ));
    }

    public boolean isUserMemberOfChat(UUID chatId, UUID senderId) {
        return this.chatRepository.isUserMemberOfChat(chatId, senderId);
    }

    public List<UUID> getMembersOfChatByChatId(UUID chatId) {
        return this.chatRepository.getMembersOfChatByChatId(chatId);
    }

    public List<ChatEntity> getAllChatsByChatTypeAndMemberId(ChatType chatType, UUID userId) {
        return this.chatRepository.getAllChatsByChatTypeAndMemberId(chatType, userId);
    }

    public List<ChatEntity> getAllChatsByMemberId(UUID memberId) {
        return this.chatRepository.getAllChatsByMemberId(memberId);
    }
}
