package com.gym.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TraineeResponse {
    private Long userId;
    private String firstName;
    private String lastName;
    private String username;
    private boolean active;
    private LocalDate dateOfBirth;
    private String address;
}
