package com.gym.service;

import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.dto.TraineeUpdateRequest;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing trainees.
 * Defines business operations for creating, updating, deleting
 * and retrieving trainee profiles.
 */
public interface TraineeService {

    /**
     * Creates a new trainee.
     *
     * @param request trainee creation request
     * @return created trainee response
     */
    TraineeResponse create(TraineeCreateRequest request);

    /**
     * Updates an existing trainee.
     *
     * @param id trainee identifier
     * @param request trainee update request
     * @return updated trainee response
     */
    TraineeResponse update(Long id, TraineeUpdateRequest request);

    /**
     * Deletes a trainee by its identifier.
     *
     * @param id trainee identifier
     */
    void delete(Long id);

    /**
     * Finds a trainee by its identifier.
     *
     * @param id trainee identifier
     * @return {@link Optional} containing the trainee if found, otherwise empty
     */
    Optional<TraineeResponse> findById(Long id);

    /**
     * Returns all trainees.
     *
     * @return list of trainee responses
     */
    List<TraineeResponse> findAll();
}
