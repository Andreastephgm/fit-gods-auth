package com.example.fit_gods_springboot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "routineExercises")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class RoutineExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRoutineExercise")
    private Long idRoutineExercise;

    @NotBlank(message = "El nombre del ejercicio no puede estar en blanco!")
    @Column(name = "exerciseName", nullable = false)
    private String exerciseName;

    @Column(name = "idExercise")
    private Long idExercise;

    @Column(name = "series")
    private Integer series;

    @Column(name = "repetitions")
    private Integer repetitions;

    @Column(name = "rest")
    private Integer rest;

    @NotNull(message = "Error: Todo ejercicio debe estar asociado a una rutina!")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRoutine", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "user"})
    private Routine routine;
}