package com.gym.service;

import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.dto.TrainerUpdateRequest;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing trainers.
 * Contains business logic for trainer lifecycle operations.
 */
public interface TrainerService {

    /**
     * Creates a new trainer.
     *
     * @param request trainer creation request
     * @return created trainer response
     */
    TrainerResponse create(TrainerCreateRequest request);

    /**
     * Updates an existing trainer.
     *
     * @param id trainer identifier
     * @param request trainer update request
     * @return updated trainer response
     */
    TrainerResponse update(Long id, TrainerUpdateRequest request);

    /**
     * Finds a trainer by its identifier.
     *
     * @param id trainer identifier
     * @return {@link Optional} containing the trainer if found, otherwise empty
     */
    Optional<TrainerResponse> findById(Long id);

    /**
     * Returns all trainers.
     *
     * @return list of trainer responses
     */
    List<TrainerResponse> findAll();
}
