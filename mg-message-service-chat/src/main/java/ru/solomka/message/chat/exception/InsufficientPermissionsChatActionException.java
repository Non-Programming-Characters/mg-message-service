package ru.solomka.message.chat.exception;

public class InsufficientPermissionsChatActionException extends RuntimeException {
    public InsufficientPermissionsChatActionException(String message) {
        super(message);
    }
}
