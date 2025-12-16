package com.gym.service;

import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing trainings.
 * Encapsulates business logic related to training operations.
 */
public interface TrainingService {

    /**
     * Creates a new training.
     *
     * @param request training creation request
     * @return created training response
     */
    TrainingResponse create(TrainingCreateRequest request);

    /**
     * Finds a training by its identifier.
     *
     * @param id training identifier
     * @return {@link Optional} containing the training if found, otherwise empty
     */
    Optional<TrainingResponse> findById(Long id);

    /**
     * Returns all trainings.
     *
     * @return list of training responses
     */
    List<TrainingResponse> findAll();
}
