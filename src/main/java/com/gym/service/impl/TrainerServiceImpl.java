package com.gym.service.impl;

import com.gym.dao.TrainerDao;
import com.gym.dto.TrainerCreateRequest;
import com.gym.dto.TrainerResponse;
import com.gym.dto.TrainerUpdateRequest;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TrainerMapper;
import com.gym.model.Trainer;
import com.gym.service.TrainerService;
import com.gym.storage.TrainerStorage;
import com.gym.util.CredentialsGenerator;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrainerServiceImpl implements TrainerService {

    private TrainerDao dao;
    private TrainerMapper mapper;
    private TrainerStorage storage;
    private CredentialsGenerator generator;

    @Autowired
    public void setDao(TrainerDao dao) {
        this.dao = dao;
    }

    @Autowired
    public void setMapper(TrainerMapper mapper) {
        this.mapper = mapper;
    }

    @Autowired
    public void setStorage(TrainerStorage storage) {
        this.storage = storage;
    }

    @Autowired
    public void setGenerator(CredentialsGenerator generator) {
        this.generator = generator;
    }

    private String generateUniqueUsername(String firstName, String lastName) {
        String base = firstName + "." + lastName;
        String username = base;
        int suffix = 1;

        List<Trainer> existing = dao.findAll();

        boolean exists;
        do {
            exists = false;
            for (Trainer t : existing) {
                if (username.equals(t.getUsername())) {
                    username = base + suffix;
                    suffix++;
                    exists = true;
                    break;
                }
            }
        } while (exists);

        return username;
    }

    @Override
    public TrainerResponse create(TrainerCreateRequest request) {
        Trainer t = mapper.toEntity(request);
        t.setUserId(System.nanoTime());
        t.setUsername(generateUniqueUsername(request.getFirstName(), request.getLastName()));
        t.setPassword(generator.generatePassword());
        t.setActive(true);
        dao.save(t);
        return mapper.toResponse(t);
    }

    @Override
    public TrainerResponse update(Long id, TrainerUpdateRequest request) {
        Trainer t = dao.findById(id).orElseThrow(()
                -> new EntityNotFoundException("Trainer not found: " + id));
        t.setSpecialization(request.getSpecialization());
        t.setActive(request.isActive());
        return mapper.toResponse(t);
    }

    @Override
    public Optional<TrainerResponse> findById(Long id) {
        return dao.findById(id).map(mapper::toResponse);
    }

    @Override
    public List<TrainerResponse> findAll() {

        List<Trainer> list = dao.findAll();

        if (list.isEmpty()) {
            throw new EntityNotFoundException("No trainers found");
        }
        return list.stream().map(mapper::toResponse).toList();
    }
}
