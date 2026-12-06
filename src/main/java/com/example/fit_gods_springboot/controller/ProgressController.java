package com.example.fit_gods_springboot.controller;

import com.example.fit_gods_springboot.model.Progress;
import com.example.fit_gods_springboot.service.ProgressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @PostMapping("/new")
    public ResponseEntity<Progress> save(@RequestBody Progress progress) {
        if (progress.getUser() == null || progress.getUser().getId() == null) {
            throw new IllegalArgumentException("El progreso debe estar asociado a un usuario válido con su ID.");
        }
        Progress newProgress = progressService.save(progress);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProgress);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Progress>> findAll() {
        return ResponseEntity.ok(progressService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Progress> findById(@PathVariable Long id) {
        Progress progress = progressService.findById(id);
        return ResponseEntity.ok(progress);
    }

    @GetMapping("/user/{idUser}")
    public ResponseEntity<List<Progress>> findByUserId(@PathVariable Long idUser) {
        List<Progress> progressList = progressService.findByUserId(idUser);
        return ResponseEntity.ok(progressList);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Progress> update(@PathVariable Long id, @RequestBody Progress progressDetails) {
        Progress existingProgress = progressService.findById(id);

        if (progressDetails.getWeight() != null) {
            existingProgress.setWeight(progressDetails.getWeight());
        }
        if (progressDetails.getDate() != null) {
            existingProgress.setDate(progressDetails.getDate());
        }
        if (progressDetails.getNotes() != null) {
            existingProgress.setNotes(progressDetails.getNotes());
        }
        if (progressDetails.getGoalWeight() != null) {
            existingProgress.setGoalWeight(progressDetails.getGoalWeight());
        }
        if (progressDetails.getUser() != null && progressDetails.getUser().getId() != null) {
            existingProgress.setUser(progressDetails.getUser());
        }

        Progress progressSave = progressService.save(existingProgress);
        return ResponseEntity.ok(progressSave);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        progressService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}