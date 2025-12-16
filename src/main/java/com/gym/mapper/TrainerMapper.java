package com.gym.mapper;

import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.model.Trainer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for converting between {@link Trainer} entities and DTOs.
 */
@Mapper(componentModel = "spring")
public interface TrainerMapper {

    /**
     * Converts trainer creation request to trainer entity.
     * @param request trainer creation request
     * @return trainer entity
     */
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "active", ignore = true)
    Trainer toEntity(TrainerCreateRequest request);

    /**
     * Converts trainer entity to response DTO.
     *
     * @param trainer trainer entity
     * @return trainer response DTO
     */
    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "username", source = "username")
    @Mapping(target = "active", source = "active")
    @Mapping(target = "specialization", source = "specialization")
    TrainerResponse toResponse(Trainer trainer);
}
