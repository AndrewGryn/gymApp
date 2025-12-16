package com.gym.mapper;

import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.model.Trainee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for converting between {@link Trainee} entities and DTOs.
 */
@Mapper(componentModel = "spring")
public interface TraineeMapper {

    /**
     * Converts trainee creation request to entity.
     *
     * @param request trainee creation request
     * @return trainee entity
     */
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "active", ignore = true)
    Trainee toEntity(TraineeCreateRequest request);

    /**
     * Converts trainee entity to response DTO.
     *
     * @param trainee trainee entity
     * @return trainee response DTO
     */
    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "username", source = "username")
    @Mapping(target = "active", source = "active")
    @Mapping(target = "dateOfBirth", source = "dateOfBirth")
    @Mapping(target = "address", source = "address")
    TraineeResponse toResponse(Trainee trainee);
}
