package com.gym;

import com.gym.dto.TraineeCreateRequest;
import com.gym.dto.TraineeResponse;
import com.gym.dto.TraineeUpdateRequest;
import com.gym.service.TraineeService;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext("com.gym");

        TraineeService traineeService = ctx.getBean(TraineeService.class);

        TraineeCreateRequest create = new TraineeCreateRequest();
        create.setFirstName("Andrew");
        create.setLastName("Hrynchyshyn");
        create.setAddress("Ivano-Frankivsk");
        create.setDateOfBirth(LocalDate.of(1994, 5, 10));

        TraineeResponse created = traineeService.create(create);
        System.out.println("CREATED: " + created);

        Long id = created.getUserId();

        Optional<TraineeResponse> found = traineeService.findById(id);
        System.out.println("FOUND: " + found.orElse(null));

        TraineeUpdateRequest update = new TraineeUpdateRequest();
        update.setAddress("Lviv");
        update.setActive(false);

        TraineeResponse updated = traineeService.update(id, update);
        System.out.println("UPDATED: " + updated);

        System.out.println("ALL TRAINEES:");
        traineeService.findAll().forEach(System.out::println);

        traineeService.delete(id);
        System.out.println("DELETED ID = " + id);

        System.out.println("AFTER DELETE:");
        System.out.println(traineeService.findById(id));

        ctx.close();
    }
}









