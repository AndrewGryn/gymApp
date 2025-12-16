package com.gym.service.impl;

import com.gym.dao.TraineeDao;
import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.dto.TraineeUpdateRequest;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TraineeMapper;
import com.gym.model.Trainee;
import com.gym.service.TraineeService;
import com.gym.storage.TraineeStorage;
import com.gym.util.CredentialsGenerator;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TraineeServiceImpl implements TraineeService {

    private TraineeDao dao;
    private TraineeMapper mapper;
    private CredentialsGenerator generator;
    private TraineeStorage storage;

    @Autowired
    public void setDao(TraineeDao dao) {
        this.dao = dao;
    }

    @Autowired
    public void setMapper(TraineeMapper mapper) {
        this.mapper = mapper;
    }

    @Autowired
    public void setGenerator(CredentialsGenerator generator) {
        this.generator = generator;
    }

    @Autowired
    public void setStorage(TraineeStorage storage) {
        this.storage = storage;
    }

    private String generateUniqueUsername(String firstName, String lastName) {
        String base = firstName + "." + lastName;
        String username = base;
        int suffix = 1;

        List<Trainee> existing = dao.findAll();

        boolean exists;
        do {
            exists = false;
            for (Trainee t : existing) {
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
    public TraineeResponse create(TraineeCreateRequest request) {
        Trainee t = mapper.toEntity(request);
        t.setUserId(System.nanoTime());
        t.setUsername(generateUniqueUsername(request.getFirstName(), request.getLastName()));
        t.setPassword(generator.generatePassword());
        t.setActive(true);
        dao.save(t);
        return mapper.toResponse(t);
    }

    @Override
    public TraineeResponse update(Long id, TraineeUpdateRequest request) {
        Trainee t = dao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Trainee not found: " + id));
        t.setAddress(request.getAddress());
        t.setActive(request.isActive());

        dao.save(t);

        return mapper.toResponse(t);
    }

    @Override
    public void delete(Long id) {
        dao.delete(id);
    }

    @Override
    public Optional<TraineeResponse> findById(Long id) {
        return dao.findById(id).map(mapper::toResponse);
    }

    @Override
    public List<TraineeResponse> findAll() {
        List<Trainee> list = dao.findAll();

        if (list.isEmpty()) {
            throw new EntityNotFoundException("No trainees found");
        }
        return list.stream().map(mapper::toResponse).toList();
    }
}
