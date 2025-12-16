package com.gym.dao.impl;

import com.gym.dao.TrainingDao;
import com.gym.model.Training;
import com.gym.storage.TrainingStorage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TrainingDaoImpl implements TrainingDao {
    private TrainingStorage storage;

    @Autowired
    public void setStorage(TrainingStorage storage) {
        this.storage = storage;
    }

    @Override
    public Training save(Training training) {
        storage.getStorage().put(training.getTrainingDate().toEpochDay(), training);
        return training;
    }

    @Override
    public Optional<Training> findById(Long id) {
        return Optional.ofNullable(storage.getStorage().get(id));
    }

    @Override
    public List<Training> findAll() {
        return new ArrayList<>(storage.getStorage().values());
    }
}
