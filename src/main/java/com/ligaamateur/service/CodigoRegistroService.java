package com.ligaamateur.service;

import com.ligaamateur.entity.CodigoRegistro;
import com.ligaamateur.entity.Usuario;
import com.ligaamateur.repository.CodigoRegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CodigoRegistroService {

    @Autowired
    private CodigoRegistroRepository codigoRegistroRepository;

    public CodigoRegistro generarCodigo(Usuario anfitrion) {
        String codigo = UUID.randomUUID().toString().substring(0, 8);
        CodigoRegistro nuevo = new CodigoRegistro();
        nuevo.setCodigo(codigo);
        nuevo.setAnfitrion(anfitrion);
        nuevo.setUsado(false);

        return codigoRegistroRepository.save(nuevo);
    }

    public boolean validarCodigo(String codigo) {
        return codigoRegistroRepository.findByCodigoAndUsadoFalse(codigo).isPresent();
    }

    public void marcarComoUsado(String codigo) {
        CodigoRegistro cr = codigoRegistroRepository.findByCodigoAndUsadoFalse(codigo)
                .orElseThrow(() -> new RuntimeException("Código no válido"));
        cr.setUsado(true);
        codigoRegistroRepository.save(cr);
    }
}
