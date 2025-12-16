package com.gym.facade;
import com.gym.dto.*;
import com.gym.service.TraineeService;
import com.gym.service.TrainerService;
import com.gym.service.TrainingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GymFacadeTest {

    @Mock
    private TraineeService traineeService;

    @Mock
    private TrainerService trainerService;

    @Mock
    private TrainingService trainingService;

    @InjectMocks
    private GymFacade facade;

    @Test
    void shouldDelegateAllMethodsToServices() {
        TraineeCreateRequest traineeReq = new TraineeCreateRequest();
        TraineeResponse traineeResp = new TraineeResponse();
        when(traineeService.create(traineeReq)).thenReturn(traineeResp);
        when(traineeService.findById(1L)).thenReturn(Optional.of(traineeResp));

        TrainerCreateRequest trainerReq = new TrainerCreateRequest();
        TrainerResponse trainerResp = new TrainerResponse();
        when(trainerService.create(trainerReq)).thenReturn(trainerResp);
        when(trainerService.findById(1L)).thenReturn(Optional.of(trainerResp));

        TrainingCreateRequest trainingReq = new TrainingCreateRequest();
        TrainingResponse trainingResp = new TrainingResponse();
        when(trainingService.create(trainingReq)).thenReturn(trainingResp);
        when(trainingService.findById(1L)).thenReturn(Optional.of(trainingResp));

        assertAll(
                "GymFacade delegation",
                () -> assertThat(facade.createTrainee(traineeReq)).isSameAs(traineeResp),
                () -> assertThat(facade.findTrainee(1L)).contains(traineeResp),
                () -> assertThat(facade.createTrainer(trainerReq)).isSameAs(trainerResp),
                () -> assertThat(facade.findTrainer(1L)).contains(trainerResp),
                () -> assertThat(facade.createTraining(trainingReq)).isSameAs(trainingResp),
                () -> assertThat(facade.findTraining(1L)).contains(trainingResp)
        );

        verify(traineeService).create(traineeReq);
        verify(traineeService).findById(1L);
        verify(trainerService).create(trainerReq);
        verify(trainerService).findById(1L);
        verify(trainingService).create(trainingReq);
        verify(trainingService).findById(1L);
    }
}