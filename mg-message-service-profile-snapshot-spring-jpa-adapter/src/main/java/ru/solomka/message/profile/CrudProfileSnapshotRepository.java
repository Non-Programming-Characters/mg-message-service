package ru.solomka.message.profile;

import org.springframework.data.jpa.repository.Query;
import ru.solomka.message.common.BaseCrudRepository;

import java.util.Optional;

public interface CrudProfileSnapshotRepository extends BaseCrudRepository<JpaProfileSnapshotEntity> {

    @Query("select jpse from JpaProfileSnapshotEntity jpse where jpse.userTag = :userTag")
    Optional<JpaProfileSnapshotEntity> getProfileByUserTag(String userTag);
}