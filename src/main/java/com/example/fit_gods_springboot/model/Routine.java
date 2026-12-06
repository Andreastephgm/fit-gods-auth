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
@Setter
@Getter
@Entity
@Table(name = "routines")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Routine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRoutine")
    private Long idRoutine;

    @NotBlank(message = "El nombre de la rutina no puede estar en blanco!")
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "objective")
    private String objective;

    @NotNull(message = "La rutina debe estar asociada a un usuario válido.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUser", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "routines"})
    private User user;
}