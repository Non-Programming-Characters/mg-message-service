package ru.solomka.message.message;

import org.springframework.data.jpa.repository.Query;
import ru.solomka.message.common.BaseCrudRepository;

import java.util.List;
import java.util.UUID;

public interface CrudMessageRepository extends BaseCrudRepository<JpaMessageEntity> {

    @Query("select jme from JpaMessageEntity jme where jme.senderId = :senderId and jme.chatId = :chatId")
    List<JpaMessageEntity> getMessagesByChatIdAndSenderId(UUID chatId, UUID senderId);

    @Query("select jme from JpaMessageEntity jme where jme.chatId = :chatId")
    List<JpaMessageEntity> getMessagesByChatId(UUID chatId);
}