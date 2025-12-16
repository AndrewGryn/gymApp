package com.gym.dto;

import lombok.Data;

@Data
public class TrainerResponse {
    private Long userId;
    private String firstName;
    private String lastName;
    private String username;
    private boolean active;
    private String specialization;
}
