package ru.solomka.message.chat.cqrs.command.handler;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.chat.ChatEntity;
import ru.solomka.message.chat.ChatService;
import ru.solomka.message.chat.ChatType;
import ru.solomka.message.chat.cqrs.command.CreateChatCommand;
import ru.solomka.message.chat.exception.ChatInitializeException;
import ru.solomka.message.chat.exception.ChatMemberException;
import ru.solomka.message.common.cqrs.CommandHandler;
import ru.solomka.message.common.exception.EntityNotFoundException;
import ru.solomka.message.profile.ProfileSnapshotService;
import ru.solomka.message.chat.ChatPrivacySettingEntity;
import ru.solomka.message.chat.ChatPrivacySettingService;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CreateChatCommandHandler implements CommandHandler<CreateChatCommand, ChatEntity> {

    @NonNull ChatService chatService;

    @NonNull ProfileSnapshotService profileSnapshotService;

    @NonNull ChatPrivacySettingService chatPrivacySettingService;

    @Override
    public ChatEntity handle(CreateChatCommand command) {
        if(!profileSnapshotService.existsById(command.getInitiatorId()))
            throw new EntityNotFoundException("User with id '%s' not found".formatted(command.getInitiatorId()));

        if(command.getMembers().size() < 2)
            throw new ChatInitializeException("The number of chat participants must be at least 2");

        if(!command.getMembers().stream().allMatch(profileSnapshotService::existsById))
            throw new ChatMemberException("The specified user(s) do not exist");

        int membersSize = command.getMembers().size();

        ChatEntity chatEntity = ChatEntity.builder()
                .ownerId(membersSize > 2 ? command.getInitiatorId() : null)
                .members(command.getMembers())
                .chatType(membersSize > 2 ? ChatType.GROUP : ChatType.DIALOG)
                .build();

        ChatEntity createdChatEntity = chatService.create(chatEntity);

        command.getMembers().stream().map(
                id -> {

                    String chatName = membersSize > 2
                            ? String.join(
                            " ",
                            command.getMembers().stream()
                                    .map(member -> profileSnapshotService.getById(member).getUserTag())
                                    .toList()
                             ).substring(0, 50)
                            : profileSnapshotService.getById(chatService.getAnotherDialogMemberByChatIdAndMemberId(createdChatEntity.getId(), id)).getUserTag();

                    return ChatPrivacySettingEntity.builder()
                            .userId(id)
                            .name(chatName)
                            .chatId(createdChatEntity.getId())
                            .isMuted(false)
                            .isPinned(false)
                            .hidden(false)
                            .syncName(true)
                            .build();
                }
        ).toList().forEach(chatPrivacySettingService::create);

        return createdChatEntity;
    }
}