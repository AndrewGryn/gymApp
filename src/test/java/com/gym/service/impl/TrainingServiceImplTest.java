package com.gym.service.impl;

import com.gym.dao.TrainingDao;
import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TrainingMapper;
import com.gym.model.Training;
import com.gym.storage.TrainingStorage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrainingServiceImplTest {

    @Mock
    private TrainingDao trainingDao;

    @Mock
    private TrainingMapper trainingMapper;

    @InjectMocks
    private TrainingServiceImpl service;

    @Test
    void createShouldCreateTrainingWhenRequestIsValid() {
        TrainingCreateRequest request = new TrainingCreateRequest();
        Training training = new Training();

        when(trainingMapper.toEntity(request)).thenReturn(training);
        when(trainingMapper.toResponse(training))
                .thenReturn(new TrainingResponse());

        TrainingResponse result = service.create(request);

        assertAll(
                "Training creation",
                () -> assertThat(result).isNotNull()
        );

        verify(trainingDao).save(training);
    }

    @Test
    void findByIdShouldReturnTrainingWhenExists() {
        Training training = new Training();

        when(trainingDao.findById(1L)).thenReturn(Optional.of(training));
        when(trainingMapper.toResponse(training))
                .thenReturn(new TrainingResponse());

        Optional<TrainingResponse> result = service.findById(1L);

        assertAll(
                "Find training",
                () -> assertThat(result).isPresent()
        );
    }

    @Test
    void findAllShouldThrowExceptionWhenNoTrainings() {
        when(trainingDao.findAll()).thenReturn(List.of());

        assertThatThrownBy(() -> service.findAll())
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("No trainings found");
    }

    @Test
    void findAllShouldReturnTrainingsWhenExists() {
        Training training = new Training();

        when(trainingDao.findAll()).thenReturn(List.of(training));
        when(trainingMapper.toResponse(training))
                .thenReturn(new TrainingResponse());

        List<TrainingResponse> result = service.findAll();

        assertThat(result).hasSize(1);
    }
    @Test
    void setStorageShouldAssignStorage() {
        TrainingStorage mockStorage = mock(TrainingStorage.class);
        TrainingServiceImpl localService = new TrainingServiceImpl();

        assertAll(
                "Set storage",
                () -> localService.setStorage(mockStorage)
        );
    }
}
