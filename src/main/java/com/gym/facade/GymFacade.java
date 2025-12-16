package com.gym.facade;

import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import com.gym.service.TraineeService;
import com.gym.service.TrainerService;
import com.gym.service.TrainingService;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class GymFacade {

    private final TraineeService traineeService;
    private final TrainerService trainerService;
    private final TrainingService trainingService;

    public GymFacade(TraineeService traineeService,
                     TrainerService trainerService,
                     TrainingService trainingService) {
        this.traineeService = traineeService;
        this.trainerService = trainerService;
        this.trainingService = trainingService;
    }

    public TraineeResponse createTrainee(TraineeCreateRequest r) {
        return traineeService.create(r);
    }

    public Optional<TraineeResponse> findTrainee(Long id) {
        return traineeService.findById(id);
    }

    public TrainerResponse createTrainer(TrainerCreateRequest r) {
        return trainerService.create(r);
    }

    public Optional<TrainerResponse> findTrainer(Long id) {
        return trainerService.findById(id);
    }

    public TrainingResponse createTraining(TrainingCreateRequest r) {
        return trainingService.create(r);
    }

    public Optional<TrainingResponse> findTraining(Long id) {
        return trainingService.findById(id);
    }
}
