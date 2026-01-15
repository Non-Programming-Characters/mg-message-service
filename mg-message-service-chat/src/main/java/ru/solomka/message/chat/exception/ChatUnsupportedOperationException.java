package ru.solomka.message.chat.exception;

public class ChatUnsupportedOperationException extends RuntimeException {
    public ChatUnsupportedOperationException(String message) {
        super(message);
    }
}
