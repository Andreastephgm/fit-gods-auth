package com.example.fit_gods_springboot.service;

import com.example.fit_gods_springboot.model.Routine;
import com.example.fit_gods_springboot.model.RoutineExercise;
import com.example.fit_gods_springboot.model.User;
import com.example.fit_gods_springboot.repository.RoutineExerciseRepository;
import com.example.fit_gods_springboot.repository.RoutineRepository;
import com.example.fit_gods_springboot.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RoutineService {

    private final RoutineRepository routineRepository;
    private final UserRepository userRepository;
    private final RoutineExerciseRepository routineExerciseRepository;

    public RoutineService(
            RoutineRepository routineRepository,
            UserRepository userRepository,
            RoutineExerciseRepository routineExerciseRepository
    ) {
        this.routineRepository = routineRepository;
        this.userRepository = userRepository;
        this.routineExerciseRepository = routineExerciseRepository;
    }

    @Transactional
    public Routine save(Routine routine) {
        if (routine.getName() != null) {
            routine.setName(routine.getName().trim());
        }
        if (routine.getObjective() != null) {
            routine.setObjective(routine.getObjective().trim());
        }

        if (routine.getUser() == null || routine.getUser().getId() == null) {
            throw new IllegalArgumentException("La rutina debe estar asociada a un usuario válido con su ID.");
        }

        User userFromDb = userRepository.findById(routine.getUser().getId())
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado con ID: " + routine.getUser().getId()));

        routine.setUser(userFromDb);
        return routineRepository.save(routine);
    }

    public List<Routine> findAll() {
        return routineRepository.findAll();
    }

    public Routine findById(Long id) {
        return routineRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Rutina con ID: " + id));
    }

    public List<Routine> findByUserId(Long idUser) {
        return routineRepository.findByUserId(idUser);
    }

    @Transactional
    public Routine update(Routine routine) {
        Routine existing = findById(routine.getIdRoutine());

        String nuevoNombre = (routine.getName() != null && !routine.getName().isBlank())
                ? routine.getName().trim()
                : existing.getName();
        existing.setName(nuevoNombre);

        if (routine.getObjective() != null) {
            existing.setObjective(routine.getObjective().trim());
        }

        Long targetUserId = (routine.getUser() != null && routine.getUser().getId() != null)
                ? routine.getUser().getId()
                : (existing.getUser() != null ? existing.getUser().getId() : null);

        if (targetUserId == null) {
            throw new IllegalArgumentException("La rutina debe estar asociada a un usuario válido.");
        }

        User userFromDb = userRepository.findById(targetUserId)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado con ID: " + targetUserId));

        existing.setUser(userFromDb);
        return routineRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Routine routine = findById(id);

        List<RoutineExercise> ejerciciosAsociados = routineExerciseRepository.findByRoutineIdRoutine(routine.getIdRoutine());
        if (ejerciciosAsociados != null && !ejerciciosAsociados.isEmpty()) {
            routineExerciseRepository.deleteAll(ejerciciosAsociados);
        }

        routineRepository.deleteById(routine.getIdRoutine());
    }
}