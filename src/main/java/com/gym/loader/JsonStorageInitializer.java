package com.gym.loader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.gym.model.Trainee;
import com.gym.model.Trainer;
import com.gym.model.Training;
import com.gym.storage.TraineeStorage;
import com.gym.storage.TrainerStorage;
import com.gym.storage.TrainingStorage;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class JsonStorageInitializer implements BeanPostProcessor {

    private final ObjectMapper objectMapper;

    @Value("${storage.trainee.path}")
    private Resource traineeResource;

    @Value("${storage.trainer.path}")
    private Resource trainerResource;

    @Value("${storage.training.path}")
    private Resource trainingResource;

    public JsonStorageInitializer() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        try {
            if (bean instanceof TraineeStorage traineeStorage) {
                List<Trainee> trainees = objectMapper.readValue(
                        traineeResource.getInputStream(),
                        new TypeReference<List<Trainee>>() {}
                );
                trainees.forEach(t -> traineeStorage.getStorage().put(t.getUserId(), t));
                System.out.println("TraineeStorage loaded " + trainees.size() + " trainees");
            }

            if (bean instanceof TrainerStorage trainerStorage) {
                List<Trainer> trainers = objectMapper.readValue(
                        trainerResource.getInputStream(),
                        new TypeReference<List<Trainer>>() {}
                );
                trainers.forEach(t -> trainerStorage.getStorage().put(t.getUserId(), t));
                System.out.println("TrainerStorage loaded " + trainers.size() + " trainers");
            }

            if (bean instanceof TrainingStorage trainingStorage) {
                List<Training> trainings = objectMapper.readValue(
                        trainingResource.getInputStream(),
                        new TypeReference<List<Training>>() {}
                );
                trainings.forEach(t -> trainingStorage.getStorage().put(
                        t.getTrainingDate().toEpochDay() + t.getTraineeId(), t
                ));
                System.out.println("TrainingStorage loaded " + trainings.size() + " trainings");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load storage", e);
        }
        return bean;
    }
}
