package ru.solomka.message.profile;

import ru.solomka.message.common.mapper.Mapper;

public class JpaProfileSnapshotProfileSnapshotMapper implements Mapper<JpaProfileSnapshotEntity, ProfileSnapshotEntity> {

    @Override
    public ProfileSnapshotEntity mapToDomain(JpaProfileSnapshotEntity infrastructureEntity) {
        return ProfileSnapshotEntity.builder()
                .id(infrastructureEntity.getId())
                .userTag(infrastructureEntity.getUserTag())
                .firstName(infrastructureEntity.getFirstName())
                .lastName(infrastructureEntity.getLastName())
                .email(infrastructureEntity.getEmail())
                .createdAt(infrastructureEntity.getCreatedAt())
                .build();
    }

    @Override
    public JpaProfileSnapshotEntity mapToInfrastructure(ProfileSnapshotEntity domainEntity) {
        return JpaProfileSnapshotEntity.builder()
                .id(domainEntity.getId())
                .userTag(domainEntity.getUserTag())
                .firstName(domainEntity.getFirstName())
                .lastName(domainEntity.getLastName())
                .email(domainEntity.getEmail())
                .createdAt(domainEntity.getCreatedAt())
                .build();
    }
}