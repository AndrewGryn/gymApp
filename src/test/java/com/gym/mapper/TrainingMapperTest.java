package com.gym.mapper;

import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import com.gym.model.Training;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TrainingMapperTest {

    private final TrainingMapper mapper = new TrainingMapperImpl();

    @Test
    void shouldMapToEntity() {
        TrainingCreateRequest request = new TrainingCreateRequest();
        request.setTraineeId(1L);
        request.setTrainerId(2L);
        request.setTrainingName("Morning Workout");
        request.setTrainingType("Strength");
        request.setTrainingDate(LocalDate.of(2025, 12, 15));
        request.setTrainingDuration(60);

        Training entity = mapper.toEntity(request);

        assertAll(
                "toEntity",
                () -> assertThat(entity.getTraineeId()).isEqualTo(1L),
                () -> assertThat(entity.getTrainerId()).isEqualTo(2L),
                () -> assertThat(entity.getTrainingName()).isEqualTo("Morning Workout"),
                () -> assertThat(entity.getTrainingType()).isEqualTo("Strength"),
                () -> assertThat(entity.getTrainingDate()).isEqualTo(LocalDate.of(2025, 12, 15)),
                () -> assertThat(entity.getTrainingDuration()).isEqualTo(60)
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToEntity() {
        assertThat(mapper.toEntity(null)).isNull();
    }

    @Test
    void shouldMapToResponse() {
        Training training = new Training();
        training.setTraineeId(1L);
        training.setTrainerId(2L);
        training.setTrainingName("Morning Workout");
        training.setTrainingType("Strength");
        training.setTrainingDate(LocalDate.of(2025, 12, 15));
        training.setTrainingDuration(60);

        TrainingResponse response = mapper.toResponse(training);

        assertAll(
                "toResponse",
                () -> assertThat(response.getTraineeId()).isEqualTo(1L),
                () -> assertThat(response.getTrainerId()).isEqualTo(2L),
                () -> assertThat(response.getTrainingName()).isEqualTo("Morning Workout"),
                () -> assertThat(response.getTrainingType()).isEqualTo("Strength"),
                () -> assertThat(response.getTrainingDate()).isEqualTo(LocalDate.of(2025, 12, 15)),
                () -> assertThat(response.getTrainingDuration()).isEqualTo(60)
        );
    }

    @Test
    void shouldReturnNullWhenMappingNullToResponse() {
        assertThat(mapper.toResponse(null)).isNull();
    }
}
