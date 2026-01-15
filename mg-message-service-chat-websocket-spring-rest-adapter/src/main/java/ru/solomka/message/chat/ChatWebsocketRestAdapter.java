package ru.solomka.message.chat;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.solomka.message.chat.request.SendMessageRequest;
import ru.solomka.message.message.WebSocketChannel;

@RestController
@RequestMapping("/api/v1/message")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatWebsocketRestAdapter {

    @NonNull WebSocketChannel webSocketChannel;


    @PostMapping("/topic/send")
    public ResponseEntity<Void> sendMessage(@RequestBody SendMessageRequest request) {
        webSocketChannel.sendTo(request.getChatId(), request.getSenderId(), request.getContent());
        return ResponseEntity.accepted().build();
    }
}