package ru.solomka.message.common.mapper;

public interface Mapper<I, D> {

    D mapToDomain(I infrastructureEntity);

    I mapToInfrastructure(D domainEntity);
}