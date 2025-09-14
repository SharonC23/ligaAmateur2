package com.ligaamateur.service;

import com.ligaamateur.entity.Equipo;
import com.ligaamateur.entity.Sancion;
import com.ligaamateur.repository.EquipoRepository;
import com.ligaamateur.repository.SancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoService {

    @Autowired
    EquipoRepository equipoRepository;

    @Autowired
    SancionRepository sancionRepository;

    public boolean registrarEquipo(Equipo equipo){
        equipoRepository.save(equipo);
        return true;
    }

    public Long contarEquiposInscritos(){
        return equipoRepository.count();
    }

    public List<Equipo> obtenerEquipos(){
        return equipoRepository.findAll();
    }

    public Equipo obtenerPorId(Long id){
        return equipoRepository.findById(id).orElseThrow();
    }

    public void eliminarPorId(Long id){
        Equipo equipo = equipoRepository.findById(id).orElseThrow();
        equipo.setActivo(false);
        equipoRepository.save(equipo);
    }

    public void eliminarSancion(Long id){
        Sancion sancion = sancionRepository.findById(id).orElseThrow();
        sancion.setActivo(false);
        sancionRepository.save(sancion);
    }

    public void actualizarEquipo(Long id, Equipo equipoActualizado) {
        equipoRepository.findById(id).map(equipo -> {
            equipo.setNombre(equipoActualizado.getNombre());
            equipo.setCiudad(equipoActualizado.getCiudad());
            equipo.setLogoUrl(equipoActualizado.getLogoUrl());
            equipo.setFechaFuncacion(equipoActualizado.getFechaFuncacion());

            equipo.setJugadores(equipoActualizado.getJugadores());

            return equipoRepository.save(equipo);
        }).orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
    }

}
