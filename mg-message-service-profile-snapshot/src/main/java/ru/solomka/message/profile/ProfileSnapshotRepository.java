package ru.solomka.message.profile;

import ru.solomka.message.common.EntityRepository;

import java.util.Optional;

public interface ProfileSnapshotRepository extends EntityRepository<ProfileSnapshotEntity> {

    Optional<ProfileSnapshotEntity> findProfileByUserTag(String userTag);
}