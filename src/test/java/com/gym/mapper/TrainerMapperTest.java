package com.gym.mapper;

import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.model.Trainer;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TrainerMapperTest {

    private final TrainerMapper mapper = new TrainerMapperImpl();

    @Test
    void shouldMapToEntity() {
        TrainerCreateRequest request = new TrainerCreateRequest();
        request.setFirstName("Mike");
        request.setLastName("Tyson");
        request.setSpecialization("Boxing");

        Trainer entity = mapper.toEntity(request);

        assertAll(
                "toEntity",
                () -> assertThat(entity.getFirstName()).isEqualTo("Mike"),
                () -> assertThat(entity.getLastName()).isEqualTo("Tyson"),
                () -> assertThat(entity.getSpecialization()).isEqualTo("Boxing")
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToEntity() {
        assertThat(mapper.toEntity(null)).isNull();
    }

    @Test
    void shouldMapToResponse() {
        Trainer trainer = new Trainer();
        trainer.setUserId(1L);
        trainer.setFirstName("Mike");
        trainer.setLastName("Tyson");
        trainer.setUsername("mike.tyson");
        trainer.setActive(true);
        trainer.setSpecialization("Boxing");

        TrainerResponse response = mapper.toResponse(trainer);

        assertAll(
                "toResponse",
                () -> assertThat(response.getUserId()).isEqualTo(1L),
                () -> assertThat(response.getFirstName()).isEqualTo("Mike"),
                () -> assertThat(response.getLastName()).isEqualTo("Tyson"),
                () -> assertThat(response.getUsername()).isEqualTo("mike.tyson"),
                () -> assertThat(response.isActive()).isTrue(),
                () -> assertThat(response.getSpecialization()).isEqualTo("Boxing")
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToResponse() {
        assertThat(mapper.toResponse(null)).isNull();
    }
}
