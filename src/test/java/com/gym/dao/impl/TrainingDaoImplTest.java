package com.gym.dao.impl;

import com.gym.model.Training;
import com.gym.storage.TrainingStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TrainingDaoImplTest {

    private TrainingDaoImpl dao;
    private TrainingStorage storage;

    @BeforeEach
    void setUp() {
        storage = new TrainingStorage();
        dao = new TrainingDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void testDaoOperations() {
        Training tr1 = new Training();
        tr1.setTrainingDate(LocalDate.of(2025, 12, 15));

        Training tr2 = new Training();
        tr2.setTrainingDate(LocalDate.of(2025, 12, 16));

        dao.save(tr1);
        dao.save(tr2);

        Optional<Training> found1 = dao.findById(tr1.getTrainingDate().toEpochDay());
        Optional<Training> found2 = dao.findById(tr2.getTrainingDate().toEpochDay());
        Optional<Training> notFound = dao.findById(9999L);

        List<Training> all = dao.findAll();

        assertAll(
                "TrainingDao CRUD",
                () -> assertThat(found1).isPresent().get().isEqualTo(tr1),
                () -> assertThat(found2).isPresent().get().isEqualTo(tr2),
                () -> assertThat(notFound).isEmpty(),
                () -> assertThat(all).containsExactlyInAnyOrder(tr1, tr2)
        );
    }
}
