package com.gym.dao.impl;

import com.gym.dao.TraineeDao;
import com.gym.model.Trainee;
import com.gym.storage.TraineeStorage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TraineeDaoImpl implements TraineeDao {

    private TraineeStorage storage;

    @Autowired
    public void setStorage(TraineeStorage storage) {
        this.storage = storage;
    }

    @Override
    public Trainee save(Trainee trainee) {
        storage.getStorage().put(trainee.getUserId(), trainee);
        return trainee;
    }

    @Override
    public Optional<Trainee> findById(Long id) {
        return Optional.ofNullable(storage.getStorage().get(id));
    }

    @Override
    public List<Trainee> findAll() {
        return new ArrayList<>(storage.getStorage().values());
    }

    @Override
    public void delete(Long id) {
        storage.getStorage().remove(id);
    }
}
