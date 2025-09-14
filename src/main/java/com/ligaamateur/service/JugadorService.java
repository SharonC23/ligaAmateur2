package com.ligaamateur.service;

import com.ligaamateur.entity.Jugador;
import com.ligaamateur.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JugadorService {

    @Autowired
    JugadorRepository jugadorRepository;

    public Jugador obtenerPorId(Long id){
        return jugadorRepository.findById(id).orElseThrow();
    }

    public void registrarJugador(Jugador jugador){
        jugadorRepository.save(jugador);
    }
}
