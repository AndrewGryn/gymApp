package com.gym.mapper;

import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import com.gym.model.Training;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for converting between {@link Training} entities and DTOs.
 */
@Mapper(componentModel = "spring")
public interface TrainingMapper {

    /**
     * Converts training creation request to entity.
     *
     * @param request training creation request
     * @return training entity
     */
    Training toEntity(TrainingCreateRequest request);

    /**
     * Converts training entity to response DTO.
     *
     * @param training training entity
     * @return training response DTO
     */
    @Mapping(target = "traineeId", source = "traineeId")
    @Mapping(target = "trainerId", source = "trainerId")
    @Mapping(target = "trainingName", source = "trainingName")
    @Mapping(target = "trainingType", source = "trainingType")
    @Mapping(target = "trainingDate", source = "trainingDate")
    @Mapping(target = "trainingDuration", source = "trainingDuration")
    TrainingResponse toResponse(Training training);
}
