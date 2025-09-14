package com.ligaamateur.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Anfitrion extends Usuario{

    @NotBlank
    private String telefonoContacto;

    private String ciudad;

    private String direccion;

    @NotBlank
    private String cedula;

    @OneToMany(mappedBy = "anfitrion")
    private List<Partido> partidosCreados;
}
