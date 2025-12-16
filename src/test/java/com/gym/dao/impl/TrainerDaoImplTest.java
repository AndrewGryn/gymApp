package com.gym.dao.impl;

import com.gym.model.Trainer;
import com.gym.storage.TrainerStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TrainerDaoImplTest {

    private TrainerDaoImpl dao;
    private TrainerStorage storage;

    @BeforeEach
    void setUp() {
        storage = new TrainerStorage();
        dao = new TrainerDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void testDaoOperations() {
        Trainer tr1 = new Trainer();
        tr1.setUserId(1L);
        tr1.setUsername("trainer1");

        Trainer tr2 = new Trainer();
        tr2.setUserId(2L);
        tr2.setUsername("trainer2");

        dao.save(tr1);
        dao.save(tr2);

        Optional<Trainer> found1 = dao.findById(1L);
        Optional<Trainer> found2 = dao.findById(2L);
        Optional<Trainer> notFound = dao.findById(3L);

        List<Trainer> all = dao.findAll();

        assertAll(
                "TrainerDao CRUD",
                () -> assertThat(found1).isPresent().get().isEqualTo(tr1),
                () -> assertThat(found2).isPresent().get().isEqualTo(tr2),
                () -> assertThat(notFound).isEmpty(),
                () -> assertThat(all).containsExactlyInAnyOrder(tr1, tr2)
        );
    }
}
