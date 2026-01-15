package ru.solomka.message.message;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.message.cqrs.GetMessagesHistoryByChatIdQuery;
import ru.solomka.message.message.response.SearchMessageHistoryResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/message")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MessagesHistoryRestAdapter {

    @NonNull CommandHandler<GetMessagesHistoryByChatIdQuery, List<MessageEntity>> getMessagesHistoryByChatIdQueryHandler;

    @GetMapping(value = "/history/search", produces = "application/json")
    public ResponseEntity<SearchMessageHistoryResponse> getMessagesHistory(@RequestParam("chatId") UUID chatId) {
        return ResponseEntity.ok(new SearchMessageHistoryResponse(
                getMessagesHistoryByChatIdQueryHandler.handle(new GetMessagesHistoryByChatIdQuery(chatId)))
        );
    }
}