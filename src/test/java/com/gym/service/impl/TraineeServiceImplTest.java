package com.gym.service.impl;

import com.gym.dao.TraineeDao;
import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.dto.TraineeUpdateRequest;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TraineeMapper;
import com.gym.model.Trainee;
import com.gym.storage.TraineeStorage;
import com.gym.util.CredentialsGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.assertAll;

@ExtendWith(MockitoExtension.class)
class TraineeServiceImplTest {

    @Mock
    private TraineeDao traineeDao;

    @Mock
    private TraineeMapper traineeMapper;

    @Mock
    private CredentialsGenerator credentialsGenerator;

    @InjectMocks
    private TraineeServiceImpl service;

    @Test
    void createShouldCreateTraineeWhenRequestIsValid() {
        TraineeCreateRequest request = new TraineeCreateRequest();
        request.setFirstName("John");
        request.setLastName("Smith");

        Trainee trainee = new Trainee();
        when(traineeMapper.toEntity(request)).thenReturn(trainee);
        when(credentialsGenerator.generatePassword()).thenReturn("password123");
        when(traineeDao.findAll()).thenReturn(List.of());
        when(traineeMapper.toResponse(any(Trainee.class))).thenReturn(new TraineeResponse());

        TraineeResponse result = service.create(request);

        assertAll(
                "Trainee creation",
                () -> assertThat(result).isNotNull(),
                () -> assertThat(trainee.getUsername()).isEqualTo("John.Smith"),
                () -> assertThat(trainee.isActive()).isTrue(),
                () -> assertThat(trainee.getPassword()).isEqualTo("password123")
        );

        verify(traineeDao).save(any(Trainee.class));
    }

    @Test
    void generateUniqueUsernameShouldAppendSuffixWhenExists() {
        Trainee existing = new Trainee();
        existing.setUsername("John.Doe");

        when(traineeDao.findAll()).thenReturn(List.of(existing));

        TraineeCreateRequest request = new TraineeCreateRequest();
        request.setFirstName("John");
        request.setLastName("Doe");

        Trainee newTrainee = new Trainee();
        when(traineeMapper.toEntity(request)).thenReturn(newTrainee);
        when(credentialsGenerator.generatePassword()).thenReturn("password123");
        when(traineeMapper.toResponse(newTrainee)).thenReturn(new TraineeResponse());

        TraineeResponse response = service.create(request);

        assertAll(
                "Username generation with suffix",
                () -> assertThat(newTrainee.getUsername()).isEqualTo("John.Doe1"),
                () -> assertThat(newTrainee.isActive()).isTrue(),
                () -> assertThat(newTrainee.getPassword()).isEqualTo("password123")
        );

        verify(traineeDao).save(newTrainee);
    }

    @Test
    void updateShouldUpdateTraineeWhenExists() {
        Trainee trainee = new Trainee();
        trainee.setUserId(1L);
        trainee.setActive(true);

        when(traineeDao.findById(1L)).thenReturn(Optional.of(trainee));
        when(traineeMapper.toResponse(trainee)).thenReturn(new TraineeResponse());

        TraineeUpdateRequest request = new TraineeUpdateRequest();
        request.setActive(false);

        TraineeResponse result = service.update(1L, request);

        assertAll(
                "Trainee update",
                () -> assertThat(result).isNotNull(),
                () -> assertThat(trainee.isActive()).isFalse()
        );

        verify(traineeDao).save(trainee);
    }

    @Test
    void updateShouldThrowExceptionWhenTraineeNotFound() {
        when(traineeDao.findById(1L)).thenReturn(Optional.empty());

        TraineeUpdateRequest request = new TraineeUpdateRequest();

        assertAll(
                () -> assertThatThrownBy(() -> service.update(1L, request))
                        .isInstanceOf(EntityNotFoundException.class)
                        .hasMessageContaining("Trainee not found")
        );
    }

    @Test
    void findByIdShouldReturnTraineeWhenExists() {
        Trainee trainee = new Trainee();
        trainee.setUserId(1L);

        when(traineeDao.findById(1L)).thenReturn(Optional.of(trainee));
        when(traineeMapper.toResponse(trainee)).thenReturn(new TraineeResponse());

        Optional<TraineeResponse> result = service.findById(1L);

        assertAll(
                "Find trainee",
                () -> assertThat(result).isPresent()
        );
    }

    @Test
    void findByIdShouldReturnEmptyWhenTraineeNotExists() {
        when(traineeDao.findById(1L)).thenReturn(Optional.empty());

        Optional<TraineeResponse> result = service.findById(1L);

        assertAll(
                "Find non-existent trainee",
                () -> assertThat(result).isEmpty()
        );
    }

    @Test
    void findAllShouldReturnSingleTrainee() {
        Trainee t = new Trainee();
        t.setUserId(1L);

        when(traineeDao.findAll()).thenReturn(List.of(t));
        when(traineeMapper.toResponse(t)).thenReturn(new TraineeResponse());

        List<TraineeResponse> result = service.findAll();

        assertAll(
                "Find all trainees - single",
                () -> assertThat(result).hasSize(1)
        );
    }

    @Test
    void findAllShouldReturnMultipleTrainees() {
        Trainee t1 = new Trainee();
        t1.setUserId(1L);
        Trainee t2 = new Trainee();
        t2.setUserId(2L);

        when(traineeDao.findAll()).thenReturn(List.of(t1, t2));
        when(traineeMapper.toResponse(t1)).thenReturn(new TraineeResponse());
        when(traineeMapper.toResponse(t2)).thenReturn(new TraineeResponse());

        List<TraineeResponse> result = service.findAll();

        assertAll(
                "Find all trainees - multiple",
                () -> assertThat(result).hasSize(2)
        );
    }

    @Test
    void findAllShouldThrowExceptionWhenEmpty() {
        when(traineeDao.findAll()).thenReturn(List.of());

        assertAll(
                "Find all trainees - empty list",
                () -> assertThatThrownBy(service::findAll)
                        .isInstanceOf(EntityNotFoundException.class)
                        .hasMessageContaining("No trainees found")
        );
    }

    @Test
    void deleteShouldCallDaoDelete() {
        assertAll(
                "Delete trainee",
                () -> service.delete(1L),
                () -> verify(traineeDao).delete(1L)
        );
    }
    @Test
    void setStorageShouldAssignStorage() {
        TraineeStorage mockStorage = mock(TraineeStorage.class);
        TraineeServiceImpl localService = new TraineeServiceImpl();

        assertAll(
                "Set storage",
                () -> localService.setStorage(mockStorage)
        );
    }
}
