package com.ligaamateur.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "sanciones")
@Where(clause = "activo = true")
public class Sancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSancion;

    @NotNull
    private LocalDate fechaSancion;

    @NotBlank
    private String tipo;

    @Nullable
    private String observacion;

    private Integer partidosSuspencion;

    private boolean activo = true;

    @ManyToOne
    @JoinColumn(name = "id_jugador")
    private Jugador jugador;
}
