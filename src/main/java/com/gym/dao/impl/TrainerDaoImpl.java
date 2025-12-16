package com.gym.dao.impl;

import com.gym.dao.TrainerDao;
import com.gym.model.Trainer;
import com.gym.storage.TrainerStorage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TrainerDaoImpl implements TrainerDao {
    private TrainerStorage storage;

    @Autowired
    public void setStorage(TrainerStorage storage) {
        this.storage = storage;
    }

    @Override
    public Trainer save(Trainer trainer) {
        storage.getStorage().put(trainer.getUserId(), trainer);
        return trainer;
    }

    @Override
    public Optional<Trainer> findById(Long id) {
        return Optional.ofNullable(storage.getStorage().get(id));
    }

    @Override
    public List<Trainer> findAll() {
        return new ArrayList<>(storage.getStorage().values());
    }
}
