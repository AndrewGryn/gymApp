package com.gym.storage;

import com.gym.model.Training;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class TrainingStorage {

    private final Map<Long, Training> storage = new HashMap<>();

    public Map<Long, Training> getStorage() {
        return storage;
    }
}
