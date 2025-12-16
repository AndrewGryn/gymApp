package com.gym.dao;

import com.gym.model.Training;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for managing {@link Training} entities.
 * Provides access methods for training persistence layer.
 */
public interface TrainingDao {

    /**
     * Saves a training entity.
     *
     * @param training training entity to save
     * @return saved training entity
     */
    Training save(Training training);

    /**
     * Finds a training by its identifier.
     *
     * @param id training identifier
     * @return {@link Optional} containing the training if found, otherwise empty
     */
    Optional<Training> findById(Long id);

    /**
     * Returns all trainings.
     *
     * @return list of all trainings
     */
    List<Training> findAll();
}
