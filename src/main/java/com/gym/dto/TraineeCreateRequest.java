package com.gym.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class TraineeCreateRequest {
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String address;
}
