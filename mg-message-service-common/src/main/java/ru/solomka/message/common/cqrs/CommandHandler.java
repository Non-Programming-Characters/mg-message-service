package ru.solomka.message.common.cqrs;

public interface CommandHandler<C, R> {

    R handle(C command);
}
