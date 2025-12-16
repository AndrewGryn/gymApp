package com.gym.service.impl;

import com.gym.dao.TrainerDao;
import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.dto.TrainerUpdateRequest;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TrainerMapper;
import com.gym.model.Trainer;
import com.gym.util.CredentialsGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrainerServiceImplTest {

    @Mock
    private TrainerDao trainerDao;

    @Mock
    private TrainerMapper trainerMapper;

    @Mock
    private CredentialsGenerator credentialsGenerator;

    @InjectMocks
    private TrainerServiceImpl service;

    @Test
    void createShouldCreateTrainerWhenRequestIsValid() {
        TrainerCreateRequest request = new TrainerCreateRequest();
        request.setFirstName("Mike");
        request.setLastName("Tyson");

        Trainer trainer = new Trainer();

        when(trainerMapper.toEntity(request)).thenReturn(trainer);
        when(credentialsGenerator.generatePassword()).thenReturn("password123");
        when(trainerDao.findAll()).thenReturn(List.of());
        when(trainerMapper.toResponse(any(Trainer.class)))
                .thenReturn(new TrainerResponse());

        TrainerResponse result = service.create(request);

        assertAll(
                "Trainer creation",
                () -> assertThat(result).isNotNull(),
                () -> assertThat(trainer.getUsername()).isNotNull(),
                () -> assertThat(trainer.isActive()).isTrue()
        );

        verify(trainerDao).save(any(Trainer.class));
    }

    @Test
    void generateUniqueUsernameShouldAppendSuffixWhenExists() {
        Trainer existing = new Trainer();
        existing.setUsername("Mike.Tyson");

        when(trainerDao.findAll()).thenReturn(List.of(existing));

        String username;
        try {
            var method = TrainerServiceImpl.class.getDeclaredMethod(
                    "generateUniqueUsername", String.class, String.class);
            method.setAccessible(true);
            username = (String) method.invoke(service, "Mike", "Tyson");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertThat(username).isEqualTo("Mike.Tyson1");
    }

    @Test
    void updateShouldUpdateTrainerWhenExists() {
        Trainer trainer = new Trainer();
        trainer.setActive(false);

        when(trainerDao.findById(1L)).thenReturn(Optional.of(trainer));
        when(trainerMapper.toResponse(trainer)).thenReturn(new TrainerResponse());

        TrainerUpdateRequest request = new TrainerUpdateRequest();
        request.setActive(true);

        TrainerResponse response = service.update(1L, request);

        assertAll(
                "Trainer update",
                () -> assertThat(trainer.isActive()).isTrue(),
                () -> assertThat(response).isNotNull()
        );
    }

    @Test
    void updateShouldThrowExceptionWhenTrainerNotFound() {
        when(trainerDao.findById(1L)).thenReturn(Optional.empty());
        TrainerUpdateRequest request = new TrainerUpdateRequest();

        assertThatThrownBy(() -> service.update(1L, request))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Trainer not found");
    }

    @Test
    void findAllShouldReturnListWhenNotEmpty() {
        Trainer trainer = new Trainer();
        when(trainerDao.findAll()).thenReturn(List.of(trainer));
        when(trainerMapper.toResponse(trainer)).thenReturn(new TrainerResponse());

        List<TrainerResponse> list = service.findAll();

        assertThat(list).hasSize(1);
    }

    @Test
    void findAllShouldThrowExceptionWhenEmpty() {
        when(trainerDao.findAll()).thenReturn(List.of());

        assertThatThrownBy(service::findAll)
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("No trainers found");
    }

    @Test
    void findByIdShouldReturnTrainerWhenExists() {
        Trainer trainer = new Trainer();
        when(trainerDao.findById(1L)).thenReturn(Optional.of(trainer));
        when(trainerMapper.toResponse(trainer)).thenReturn(new TrainerResponse());

        var result = service.findById(1L);

        assertThat(result).isPresent();
    }

    @Test
    void findByIdShouldReturnEmptyWhenNotExists() {
        when(trainerDao.findById(1L)).thenReturn(Optional.empty());

        var result = service.findById(1L);

        assertThat(result).isEmpty();
    }

    @Test
    void setStorageShouldSetValue() {
        service.setStorage(mock(com.gym.storage.TrainerStorage.class));
    }
}
