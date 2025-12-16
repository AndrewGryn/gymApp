package com.gym.service.impl;

import com.gym.dao.TrainingDao;
import com.gym.dto.TrainingCreateRequest;
import com.gym.dto.TrainingResponse;
import com.gym.exception.EntityNotFoundException;
import com.gym.mapper.TrainingMapper;
import com.gym.model.Training;
import com.gym.service.TrainingService;
import com.gym.storage.TrainingStorage;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrainingServiceImpl implements TrainingService {

    private TrainingDao dao;
    private TrainingMapper mapper;
    private TrainingStorage storage;

    @Autowired
    public void setDao(TrainingDao dao) {
        this.dao = dao;
    }

    @Autowired
    public void setMapper(TrainingMapper mapper) {
        this.mapper = mapper;
    }

    @Autowired
    public void setStorage(TrainingStorage storage) {
        this.storage = storage;
    }

    @Override
    public TrainingResponse create(TrainingCreateRequest request) {
        Training t = mapper.toEntity(request);
        t.setTrainingDate(request.getTrainingDate());
        t.setTrainingName(request.getTrainingName());
        t.setTrainingType(request.getTrainingType());
        t.setTraineeId(request.getTraineeId());
        t.setTrainerId(request.getTrainerId());
        t.setTrainingDuration(request.getTrainingDuration());
        dao.save(t);
        return mapper.toResponse(t);
    }

    @Override
    public Optional<TrainingResponse> findById(Long id) {
        return dao.findById(id).map(mapper::toResponse);
    }

    @Override
    public List<TrainingResponse> findAll() {

        List<Training> list = dao.findAll();

        if (list.isEmpty()) {
            throw new EntityNotFoundException("No trainings found");
        }
        return list.stream().map(mapper::toResponse).toList();
    }
}
