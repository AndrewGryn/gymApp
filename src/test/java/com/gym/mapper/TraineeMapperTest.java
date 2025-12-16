package com.gym.mapper;

import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.model.Trainee;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TraineeMapperTest {

    private final TraineeMapper mapper = new TraineeMapperImpl();

    @Test
    void shouldMapToEntity() {
        TraineeCreateRequest request = new TraineeCreateRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setAddress("Street 1");
        request.setDateOfBirth(LocalDate.of(1990, 1, 1));

        Trainee entity = mapper.toEntity(request);

        assertAll(
                "toEntity",
                () -> assertThat(entity.getFirstName()).isEqualTo("John"),
                () -> assertThat(entity.getLastName()).isEqualTo("Doe"),
                () -> assertThat(entity.getAddress()).isEqualTo("Street 1"),
                () -> assertThat(entity.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 1, 1))
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToEntity() {
        assertThat(mapper.toEntity(null)).isNull();
    }

    @Test
    void shouldMapToResponse() {
        Trainee trainee = new Trainee();
        trainee.setUserId(1L);
        trainee.setFirstName("John");
        trainee.setLastName("Doe");
        trainee.setUsername("john.doe");
        trainee.setActive(true);
        trainee.setAddress("Street 1");
        trainee.setDateOfBirth(LocalDate.of(1990, 1, 1));

        TraineeResponse response = mapper.toResponse(trainee);

        assertAll(
                "toResponse",
                () -> assertThat(response.getUserId()).isEqualTo(1L),
                () -> assertThat(response.getFirstName()).isEqualTo("John"),
                () -> assertThat(response.getLastName()).isEqualTo("Doe"),
                () -> assertThat(response.getUsername()).isEqualTo("john.doe"),
                () -> assertThat(response.isActive()).isTrue(),
                () -> assertThat(response.getAddress()).isEqualTo("Street 1"),
                () -> assertThat(response.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 1, 1))
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToResponse() {
        assertThat(mapper.toResponse(null)).isNull();
    }
}