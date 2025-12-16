package com.gym.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class TrainingCreateRequest {
    private Long traineeId;
    private Long trainerId;
    private String trainingName;
    private String trainingType;
    private LocalDate trainingDate;
    private int trainingDuration;
}
