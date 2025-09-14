package com.ligaamateur.controller;

import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.entity.Equipo;
import com.ligaamateur.entity.Partido;
import com.ligaamateur.service.AnfitrionService;
import com.ligaamateur.service.EquipoService;
import com.ligaamateur.service.PartidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Objects;

@Controller
@RequestMapping("/anfitrion/partidos")
public class PartidoController {

    @Autowired
    EquipoService equipoService;

    @Autowired
    PartidoService partidoService;

    @Autowired
    AnfitrionService anfitrionService;

    @GetMapping("/index")
    public String mostrarPartidos(Model model, Authentication authentication) {
        model.addAttribute("paginaActual", "partidos");
        model.addAttribute("partidos", partidoService.partidos());
        Anfitrion anfitrion = anfitrionService.encontrarPorEmail(authentication.getName());
        model.addAttribute("nombre", anfitrion.getNombres());
        return "partidos";
    }

    @GetMapping("/crear")
    public String mostrarPartidosform(@RequestParam(required = false, name = "id") Long id, Model model) {
        Partido partido = new Partido();

        if(id != null){
            partido = partidoService.obtenerPorId(id);
        }

        model.addAttribute("partido", partido);
        model.addAttribute("equipos", equipoService.obtenerEquipos());
        return "registrarPartido";
    }

    @PostMapping("/crear")
    public String crearPartido(@ModelAttribute Partido partido, @RequestParam(name = "idEquipoA") Long idA, @RequestParam(name = "idEquipoB") Long idB, Authentication authentication, RedirectAttributes redirectAttributes) {

        System.out.println(idA);
        System.out.println(idB);

        if(Objects.equals(idA, idB)){
            redirectAttributes.addFlashAttribute("mismoEquipo", true);
            return "redirect:/anfitrion/partidos/crear";
        }

        Equipo equipoA = equipoService.obtenerPorId(idA);
        Equipo equipoB = equipoService.obtenerPorId(idB);
        String email = authentication.getName();

        partido.setEquipoA(equipoA);
        partido.setEquipoB(equipoB);
        partido.setEstado("PENDIENTE");

        partidoService.registrarPartido(partido, email);

        return "redirect:/anfitrion/partidos/index";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPartidos(@PathVariable Long id) {
        partidoService.eliminarPartido(id);
        return "redirect:/anfitrion/partidos/index";
    }
}
