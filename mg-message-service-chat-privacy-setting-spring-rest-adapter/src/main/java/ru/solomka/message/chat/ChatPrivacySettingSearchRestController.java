package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.solomka.message.chat.cqrs.query.GetChatPrivacySettingByUserIdAndChatIdQuery;
import ru.solomka.message.common.cqrs.CommandHandler;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/message/chat")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatPrivacySettingSearchRestController {

    @NonNull CommandHandler<GetChatPrivacySettingByUserIdAndChatIdQuery, ChatPrivacySettingEntity> getChatPrivacySettingByChatIdAndUserIdQueryHandler;

    @GetMapping(value = "/{chatId}/privacy", produces = "application/json")
    public ResponseEntity<ChatPrivacySettingEntity> getChatPrivacy(@PathVariable("chatId") UUID chatId,
                                                                   @RequestParam("userId") UUID userId) {
        return ResponseEntity.ok(getChatPrivacySettingByChatIdAndUserIdQueryHandler.handle(
                new GetChatPrivacySettingByUserIdAndChatIdQuery(chatId, userId)
        ));
    }
}
