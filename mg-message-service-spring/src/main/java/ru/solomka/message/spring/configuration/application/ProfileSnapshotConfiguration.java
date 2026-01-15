package ru.solomka.message.spring.configuration.application;

import jakarta.annotation.Nonnull;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import ru.solomka.message.common.mapper.Mapper;
import ru.solomka.message.profile.*;

@Configuration
@EnableJpaRepositories(basePackageClasses = CrudProfileSnapshotRepository.class)
@EntityScan(basePackageClasses = JpaProfileSnapshotEntity.class)
public class ProfileSnapshotConfiguration {

    @Bean
    ProfileSnapshotService profileSnapshotService(@Nonnull ProfileSnapshotRepository profileSnapshotRepository) {
        return new ProfileSnapshotService(profileSnapshotRepository);
    }

    @Bean
    CrudProfileSnapshotRepositoryAdapter crudProfileSnapshotRepositoryAdapter(@Nonnull CrudProfileSnapshotRepository crudProfileSnapshotRepository,
                                                                              @Nonnull Mapper<JpaProfileSnapshotEntity, ProfileSnapshotEntity> mapper) {
        return new CrudProfileSnapshotRepositoryAdapter(crudProfileSnapshotRepository, mapper);
    }

    @Bean
    JpaProfileSnapshotProfileSnapshotMapper jpaProfileSnapshotProfileSnapshotMapper() {
        return new JpaProfileSnapshotProfileSnapshotMapper();
    }
}