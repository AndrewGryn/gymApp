package com.gym.dao.impl;

import com.gym.model.Trainee;
import com.gym.storage.TraineeStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class TraineeDaoImplTest {

    private TraineeDaoImpl dao;
    private TraineeStorage storage;

    @BeforeEach
    void setUp() {
        storage = new TraineeStorage();
        dao = new TraineeDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void testDaoOperations() {
        Trainee t1 = new Trainee();
        t1.setUserId(1L);
        t1.setUsername("user1");

        Trainee t2 = new Trainee();
        t2.setUserId(2L);
        t2.setUsername("user2");

        dao.save(t1);
        dao.save(t2);

        Optional<Trainee> found1 = dao.findById(1L);
        Optional<Trainee> found2 = dao.findById(2L);
        Optional<Trainee> notFound = dao.findById(3L);

        List<Trainee> all = dao.findAll();

        dao.delete(1L);
        Optional<Trainee> afterDelete = dao.findById(1L);

        assertAll(
                "TraineeDao CRUD",
                () -> assertThat(found1).isPresent().get().isEqualTo(t1),
                () -> assertThat(found2).isPresent().get().isEqualTo(t2),
                () -> assertThat(notFound).isEmpty(),
                () -> assertThat(all).containsExactlyInAnyOrder(t1, t2),
                () -> assertThat(afterDelete).isEmpty()
        );
    }
}
