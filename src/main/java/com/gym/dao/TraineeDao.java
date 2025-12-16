package com.gym.dao;

import com.gym.model.Trainee;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for managing {@link Trainee} entities.
 * Provides basic CRUD operations for trainee persistence layer.
 */
public interface TraineeDao {

    /**
     * Saves a trainee entity.
     * If the trainee already exists, it will be updated.
     * Otherwise, a new trainee will be created.
     *
     * @param trainee trainee entity to save
     * @return saved trainee entity
     */
    Trainee save(Trainee trainee);

    /**
     * Finds a trainee by its identifier.
     *
     * @param id trainee identifier
     * @return {@link Optional} containing the trainee if found, otherwise empty
     */
    Optional<Trainee> findById(Long id);

    /**
     * Returns all trainees.
     *
     * @return list of all trainees
     */
    List<Trainee> findAll();

    /**
     * Deletes a trainee by its identifier.
     *
     * @param id trainee identifier
     */
    void delete(Long id);
}
