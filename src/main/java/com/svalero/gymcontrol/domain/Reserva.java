
package com.svalero.gymcontrol.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "reservas",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"socio_id", "clase_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime fechaReserva;

    @NotBlank
    @Column(nullable = false)
    private String estado;

    @NotNull
    @Column(nullable = false)
    private Boolean asistencia = false;

    private LocalDateTime fechaCancelacion;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Float precio;

    private String observaciones;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "clase_id", nullable = false)
    private Clase clase;
}
