package ru.solomka.message.chat;

import org.springframework.web.bind.annotation.PathVariable;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.solomka.message.chat.cqrs.query.*;
import ru.solomka.message.common.cqrs.CommandHandler;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/message/chats")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatSearchRestController {

    @NonNull CommandHandler<GetChatByChatIdQuery, ChatEntity> getChatByChatIdQueryHandler;

    @NonNull CommandHandler<GetAllChatsByChatTypeAndMemberIdQuery, List<ChatEntity>> getAllChatsByChatTypeAndMemberIdQueryHandler;
    @NonNull CommandHandler<GetAllChatsByMemberIdQuery, List<ChatEntity>> getAllChatsByMemberIdQueryHandler;

    @GetMapping(value = "/search", produces = "application/json")
    public ResponseEntity<List<ChatEntity>> getGlobalChats(@RequestParam("searchBy") String searchBy,
                                                           @RequestParam("value") Object value) {

        switch (searchBy.toLowerCase()) {
            case "chat-id" -> {
                return ResponseEntity.ok(Collections.singletonList(getChatByChatIdQueryHandler.handle(
                        new GetChatByChatIdQuery(UUID.fromString(String.valueOf(value)))
                )));
            }
            default -> throw new IllegalArgumentException("Invalid search parameter");
        }
    }

    @GetMapping(value = "/{userId}/search", produces = "application/json")
    public ResponseEntity<List<ChatEntity>> getLocalUserChats(@PathVariable("userId") UUID userId,
                                                              @RequestParam(value = "searchBy", defaultValue = "") String searchBy,
                                                              @RequestParam(value = "value", defaultValue = "", required = false) Object value) {
        switch (searchBy.toLowerCase()) {
            case "" -> {
                return ResponseEntity.ok(getAllChatsByMemberIdQueryHandler.handle(
                        new GetAllChatsByMemberIdQuery(userId)
                ));
            }
            case "chat-type" -> {
                return ResponseEntity.ok(getAllChatsByChatTypeAndMemberIdQueryHandler.handle(
                        new GetAllChatsByChatTypeAndMemberIdQuery(userId, ChatType.valueOf(String.valueOf(value).toUpperCase()))
                ));
            }
            default -> throw new IllegalArgumentException("Invalid search parameter");
        }
    }
}