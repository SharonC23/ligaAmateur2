package com.ligaamateur.service;

import com.ligaamateur.entity.Sancion;
import com.ligaamateur.repository.SancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SancionService {

    @Autowired
    SancionRepository sancionRepository;

    public void registrarSancion(Sancion sancion){
        sancionRepository.save(sancion);
    }
}
