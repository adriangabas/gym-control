
package com.svalero.gymcontrol.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "pagos")
@Getter
@Setter
@NoArgsConstructor
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String concepto;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Float importe;

    @NotNull
    @Column(nullable = false)
    private LocalDate fechaEmision;

    @NotNull
    @Column(nullable = false)
    private LocalDate fechaVencimiento;

    private LocalDate fechaPago;

    @NotBlank
    @Column(nullable = false)
    private String estado;

    private String metodoPago;

    private String referencia;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;
}
