package ru.solomka.message.chat;

import org.springframework.data.jpa.repository.Query;
import ru.solomka.message.common.BaseCrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CrudChatRepository extends BaseCrudRepository<JpaChatEntity> {

    @Query("select jce from JpaChatEntity jce where jce.chatType = :chatType and :memberId member of jce.members")
    List<JpaChatEntity> getAllChatsByChatTypeAndMemberId(ChatType chatType, UUID memberId);

    @Query("select jce from JpaChatEntity jce where :memberId member of jce.members")
    List<JpaChatEntity> getAllChatsByMemberId(UUID memberId);

    @Query("select jce.members from JpaChatEntity jce where jce.id = :chatId")
    List<UUID> getMembersOfChatByChatId(UUID chatId);

    @Query("select count(jce) > 0 from JpaChatEntity jce where jce.id = :chatId and :userId member of jce.members")
    boolean isUserMemberOfChat(UUID chatId, UUID userId);
}