package ru.solomka.message.profile;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import ru.solomka.message.common.BaseCrudRepositoryAdapter;
import ru.solomka.message.common.mapper.Mapper;

import java.util.Optional;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CrudProfileSnapshotRepositoryAdapter extends BaseCrudRepositoryAdapter<JpaProfileSnapshotEntity, ProfileSnapshotEntity> implements ProfileSnapshotRepository {

    @NonNull CrudProfileSnapshotRepository crudProfileSnapshotRepository;
    @NonNull Mapper<JpaProfileSnapshotEntity, ProfileSnapshotEntity> mapper;

    public CrudProfileSnapshotRepositoryAdapter(@NonNull CrudProfileSnapshotRepository repository,
                                               @NonNull Mapper<JpaProfileSnapshotEntity, ProfileSnapshotEntity> mapper) {
        super(repository, mapper);
        this.crudProfileSnapshotRepository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<ProfileSnapshotEntity> findProfileByUserTag(String userTag) {
        return crudProfileSnapshotRepository.getProfileByUserTag(userTag).map(mapper::mapToDomain);
    }
}