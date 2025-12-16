package com.gym.storage;

import com.gym.model.Trainee;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class TraineeStorage {

    private final Map<Long, Trainee> storage = new HashMap<>();

    public Map<Long, Trainee> getStorage() {
        return storage;
    }

}
