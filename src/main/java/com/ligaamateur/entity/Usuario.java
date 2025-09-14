package com.ligaamateur.entity;

import com.ligaamateur.config.enums.RolEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.annotations.Where;

@Entity
@Data
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@Where(clause = "activo = true")
public abstract class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    private String nombres;

    private String apellidos;

    private boolean activo = true;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @Enumerated(EnumType.STRING)
    private RolEnum rol;
}
