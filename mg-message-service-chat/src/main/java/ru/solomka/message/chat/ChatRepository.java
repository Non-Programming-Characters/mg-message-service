package ru.solomka.message.chat;

import ru.solomka.message.common.EntityRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChatRepository extends EntityRepository<ChatEntity> {

    List<ChatEntity> getAllChatsByChatTypeAndMemberId(ChatType chatType, UUID memberId);

    List<ChatEntity> getAllChatsByMemberId(UUID memberId);

    boolean isUserMemberOfChat(UUID chatId, UUID userId);

    List<UUID> getMembersOfChatByChatId(UUID chatId);

}