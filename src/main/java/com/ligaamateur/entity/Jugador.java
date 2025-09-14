package com.ligaamateur.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.Where;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "jugadores")
@Where(clause = "activo = true")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long idJugador;

    @Min(value = 0)
    @Max(value = 99)
    private Integer dorsal;

    private String nombre;

    private LocalDate fechaNacimiento;

    private String posicion;

    private boolean activo = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @OneToMany(mappedBy = "jugador", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Sancion> sanciones = new ArrayList<>();
}
