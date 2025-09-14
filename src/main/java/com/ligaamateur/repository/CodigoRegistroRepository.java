package com.ligaamateur.repository;

import com.ligaamateur.entity.CodigoRegistro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CodigoRegistroRepository extends JpaRepository<CodigoRegistro, Long> {
    Optional<CodigoRegistro> findByCodigoAndUsadoFalse(String codigo);
}
