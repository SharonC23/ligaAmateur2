package com.ligaamateur.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.Where;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Table(name = "partidos")
@Where(clause = "activo = true")
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPartido;

    @ManyToOne
    @JoinColumn(name = "id_equipo_a")
    private Equipo equipoA;

    @ManyToOne
    @JoinColumn(name = "id_equipo_b")
    private Equipo equipoB;

    private String lugar;

    private String estado;

    private Integer resultadoLocal;

    private Integer resultadoVisitante;

    @NotNull
    private LocalDate fecha;

    @NotNull
    private LocalTime hora;

    private boolean activo = true;

    @ManyToOne
    @JoinColumn(name = "id_anfitrion")
    private Anfitrion anfitrion;
}
