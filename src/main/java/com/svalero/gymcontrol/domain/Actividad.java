package com.svalero.gymcontrol.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "actividades")
@Getter
@Setter
@NoArgsConstructor
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @NotBlank
    @Column(nullable = false)
    private String nivel;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer duracion;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer aforoMaximo;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Float precio;

    @NotNull
    @Column(nullable = false)
    private Boolean activa = true;

    @NotNull
    @Column(nullable = false)
    private LocalDate fechaCreacion;

    @JsonIgnore
    @OneToMany(mappedBy = "actividad")
    private List<Clase> clases;
}