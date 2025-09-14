package com.ligaamateur.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "codigos_registros")
public class CodigoRegistro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCodigo;

    private String codigo;

    private boolean usado = false;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario anfitrion;
}