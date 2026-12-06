package com.example.fit_gods_springboot.controller;

import com.example.fit_gods_springboot.model.Routine;
import com.example.fit_gods_springboot.model.RoutineExercise;
import com.example.fit_gods_springboot.service.RoutineExerciseService;
import com.example.fit_gods_springboot.service.RoutineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routine-exercises")
@CrossOrigin(origins = "*")
public class RoutineExerciseController {

    private final RoutineExerciseService routineExerciseService;
    private final RoutineService routineService;

    public RoutineExerciseController(
            RoutineExerciseService routineExerciseService,
            RoutineService routineService
    ) {
        this.routineExerciseService = routineExerciseService;
        this.routineService = routineService;
    }

    // POST: http://localhost:8080/api/routine-exercises/new
    @PostMapping("/new")
    public ResponseEntity<RoutineExercise> save(@RequestBody RoutineExercise routineExercise) {
        if (routineExercise.getRoutine() != null && routineExercise.getRoutine().getIdRoutine() != null) {
            Routine rutinaBD = routineService.findById(routineExercise.getRoutine().getIdRoutine());
            routineExercise.setRoutine(rutinaBD);
        }
        RoutineExercise newRecord = routineExerciseService.save(routineExercise);
        return ResponseEntity.status(HttpStatus.CREATED).body(newRecord);
    }

    // GET: http://localhost:8080/api/routine-exercises/all
    @GetMapping("/all")
    public ResponseEntity<List<RoutineExercise>> findAll() {
        return ResponseEntity.ok(routineExerciseService.findAll());
    }

    // GET: http://localhost:8080/api/routine-exercises/{id}
    @GetMapping("/{id}")
    public ResponseEntity<RoutineExercise> findById(@PathVariable Long id) {
        RoutineExercise routineExercise = routineExerciseService.findById(id);
        return ResponseEntity.ok(routineExercise);
    }

    // GET: http://localhost:8080/api/routine-exercises/routine/{idRoutine}
    @GetMapping("/routine/{idRoutine}")
    public ResponseEntity<List<RoutineExercise>> findByRoutineId(@PathVariable Long idRoutine) {
        return ResponseEntity.ok(routineExerciseService.findByRoutineId(idRoutine));
    }

    // PUT: http://localhost:8080/api/routine-exercises/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<RoutineExercise> update(@PathVariable Long id, @RequestBody RoutineExercise details) {
        RoutineExercise existingRoutineExercise = routineExerciseService.findById(id);

        if (details.getExerciseName() != null && !details.getExerciseName().isBlank()) {
            existingRoutineExercise.setExerciseName(details.getExerciseName().trim());
        }
        if (details.getSeries() != null) {
            existingRoutineExercise.setSeries(details.getSeries());
        }
        if (details.getRepetitions() != null) {
            existingRoutineExercise.setRepetitions(details.getRepetitions());
        }
        if (details.getRest() != null) {
            existingRoutineExercise.setRest(details.getRest());
        }
        if (details.getRoutine() != null && details.getRoutine().getIdRoutine() != null) {
            Routine rutinaBD = routineService.findById(details.getRoutine().getIdRoutine());
            existingRoutineExercise.setRoutine(rutinaBD);
        }

        RoutineExercise routineExerciseUpdate = routineExerciseService.save(existingRoutineExercise);
        return ResponseEntity.ok(routineExerciseUpdate);
    }

    // DELETE: http://localhost:8080/api/routine-exercises/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        routineExerciseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}