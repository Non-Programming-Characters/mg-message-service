package ru.solomka.message.profile;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.EntityService;
import ru.solomka.message.common.exception.EntityNotFoundException;

import java.util.Optional;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProfileSnapshotService extends EntityService<ProfileSnapshotEntity> {

    @NonNull ProfileSnapshotRepository profileSnapshotRepository;

    public ProfileSnapshotService(@NonNull ProfileSnapshotRepository repository) {
        super(repository);
        this.profileSnapshotRepository = repository;
    }

    public ProfileSnapshotEntity getProfileByUserTag(String userTag) {
        return this.profileSnapshotRepository.findProfileByUserTag(userTag)
                .orElseThrow(() -> new EntityNotFoundException("Profile with user tag '%s' not found"));
    }

    public Optional<ProfileSnapshotEntity> findProfileByUserTag(String userTag) {
        return this.profileSnapshotRepository.findProfileByUserTag(userTag);
    }
}