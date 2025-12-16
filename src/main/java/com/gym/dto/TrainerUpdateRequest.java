package com.gym.dto;

import lombok.Data;

@Data
public class TrainerUpdateRequest {
    private String specialization;
    private boolean active;
}
