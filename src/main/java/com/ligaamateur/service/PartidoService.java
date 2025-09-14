package com.ligaamateur.service;

import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.entity.Partido;
import com.ligaamateur.repository.AnfitrionRepository;
import com.ligaamateur.repository.PartidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartidoService {

    @Autowired
    PartidoRepository partidoRepository;

    @Autowired
    AnfitrionRepository anfitrionRepository;

    public void registrarPartido(Partido partido, String email){
        Anfitrion anfitrion = anfitrionRepository.findByemail(email);
        partido.setAnfitrion(anfitrion);
        partidoRepository.save(partido);
    }

    public List<Partido> partidos(){
        return partidoRepository.findAll();
    }

    public void eliminarPartido(Long id){
        Partido partido = partidoRepository.findById(id).orElseThrow();
        partido.setActivo(false);
        partidoRepository.save(partido);
    }

    public Partido obtenerPorId(Long id){
        return partidoRepository.findById(id).orElseThrow();
    }

    public List<Partido> obtenerPartidosOrdenadosPorFechaYHora(){
        return partidoRepository.findAllByOrderByFechaAscHoraAsc();
    }

    public void registrarResultadoPartido(Long idPartido, Integer resultadoA, Integer resultadoB){
        Partido partido = partidoRepository.findById(idPartido).orElseThrow();
        partido.setResultadoLocal(resultadoA);
        partido.setResultadoVisitante(resultadoB);
        partido.setEstado("FINALIZADO");
        partidoRepository.save(partido);
    }
}
