package com.example.fit_gods_springboot.controller;

import com.example.fit_gods_springboot.model.Routine;
import com.example.fit_gods_springboot.service.RoutineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routines")
@CrossOrigin(origins = "*")
public class RoutineController {

    private final RoutineService routineService;

    public RoutineController(RoutineService routineService) {
        this.routineService = routineService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Routine>> findAll() {
        return ResponseEntity.ok(routineService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Routine> findById(@PathVariable Long id) {
        return ResponseEntity.ok(routineService.findById(id));
    }

    @GetMapping("/user/{idUser}")
    public ResponseEntity<List<Routine>> findByUserId(@PathVariable Long idUser) {
        return ResponseEntity.ok(routineService.findByUserId(idUser));
    }

    @PostMapping("/new")
    public ResponseEntity<Routine> save(@RequestBody Routine routine) {
        Routine created = routineService.save(routine);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Routine> update(@PathVariable Long id, @RequestBody Routine routineDetails) {
        Routine existingRoutine = routineService.findById(id);

        if (routineDetails.getName() != null && !routineDetails.getName().isBlank()) {
            existingRoutine.setName(routineDetails.getName().trim());
        }
        if (routineDetails.getObjective() != null) {
            existingRoutine.setObjective(routineDetails.getObjective().trim());
        }
        if (routineDetails.getUser() != null && routineDetails.getUser().getId() != null) {
            existingRoutine.setUser(routineDetails.getUser());
        }

        Routine updated = routineService.update(existingRoutine);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        routineService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}