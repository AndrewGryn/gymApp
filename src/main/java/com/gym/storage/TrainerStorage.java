package com.gym.storage;

import com.gym.model.Trainer;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class TrainerStorage {

    private final Map<Long, Trainer> storage = new HashMap<>();

    public Map<Long, Trainer> getStorage() {
        return storage;
    }
}
