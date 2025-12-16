package com.gym.dao;

import com.gym.model.Trainer;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for managing {@link Trainer} entities.
 * Defines persistence operations for trainers.
 */
public interface TrainerDao {

    /**
     * Saves a trainer entity.
     * If the trainer already exists, it will be updated.
     * Otherwise, a new trainer will be created.
     *
     * @param trainer trainer entity to save
     * @return saved trainer entity
     */
    Trainer save(Trainer trainer);

    /**
     * Finds a trainer by its identifier.
     *
     * @param id trainer identifier
     * @return {@link Optional} containing the trainer if found, otherwise empty
     */
    Optional<Trainer> findById(Long id);

    /**
     * Returns all trainers.
     *
     * @return list of all trainers
     */
    List<Trainer> findAll();
}
