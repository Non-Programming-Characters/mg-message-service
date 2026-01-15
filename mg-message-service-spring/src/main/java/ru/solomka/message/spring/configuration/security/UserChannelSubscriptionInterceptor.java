package ru.solomka.message.spring.configuration.security;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
public class UserChannelSubscriptionInterceptor implements ChannelInterceptor {

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
        StompCommand command = accessor.getCommand();

        if (StompCommand.SUBSCRIBE.equals(command)) {
            String destination = accessor.getDestination();
            if (destination != null && destination.startsWith("/topic/users/")) {
                UUID userIdFromSession = getSessionUserId(accessor);
                UUID userIdFromDestination = extractUserIdFromDestination(destination);

                if (!userIdFromDestination.equals(userIdFromSession)) {
                    throw new SecurityException("Access denied: cannot subscribe to another user's channel");
                }
            }
        }
        return message;
    }

    private UUID getSessionUserId(StompHeaderAccessor accessor) {
        Map<String, Object> sessionAttrs = accessor.getSessionAttributes();
        if (sessionAttrs == null) throw new SecurityException("No session");
        Object userId = sessionAttrs.get("userId");
        if (userId == null) throw new SecurityException("User not authenticated");
        return (UUID) userId;
    }

    private UUID extractUserIdFromDestination(String dest) {
        try {
            String[] parts = dest.split("/");
            if (parts.length >= 4 && "users".equals(parts[2])) {
                return UUID.fromString(parts[3]);
            }
        } catch (Exception e) {
        }
        throw new IllegalArgumentException("Invalid destination: " + dest);
    }
}
