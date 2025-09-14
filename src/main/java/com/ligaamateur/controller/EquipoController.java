package com.ligaamateur.controller;

import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.entity.Equipo;
import com.ligaamateur.entity.Jugador;
import com.ligaamateur.entity.Sancion;
import com.ligaamateur.repository.EquipoRepository;
import com.ligaamateur.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class EquipoController {

    @Autowired
    EquipoService equipoService;

    @Autowired
    CodigoRegistroService codigoRegistroService;

    @Autowired
    SancionService sancionService;

    @Autowired
    AnfitrionService anfitrionService;

    @Autowired
    JugadorService jugadorService;

    @GetMapping("/registroEquipos")
    public String mostrarFormulario(Model model) {
        model.addAttribute("equipo", new Equipo());
        return "registroEquipos";
    }

    @PostMapping("/registroEquipos")
    public String registrarEquipo(@ModelAttribute Equipo equipo, @RequestParam String codigo, Model model) {
        if(equipo.getFechaFuncacion().isAfter(LocalDate.now())){
            model.addAttribute("fechaInvalida", true);
            return "registroEquipos";
        }
        if (equipo.getJugadores() != null) {
            for (Jugador jugador : equipo.getJugadores()) {
                jugador.setEquipo(equipo);
            }
        }
        if (!codigoRegistroService.validarCodigo(codigo)) {
            model.addAttribute("error", true);
            return "registroEquipos";
        }

        codigoRegistroService.marcarComoUsado(codigo);

        if(equipoService.registrarEquipo(equipo)){
            model.addAttribute("mensaje", "¡Equipo registrado con éxito!");
        }
        model.addAttribute("equipo", new Equipo());
        return "registroEquipos";
    }

    @GetMapping("/anfitrion/equipos/index")
    public String mostrarEquipos(Model model, Authentication authentication) {
        model.addAttribute("paginaActual", "equipos");
        model.addAttribute("equipos",equipoService.obtenerEquipos());
        Anfitrion anfitrion = anfitrionService.encontrarPorEmail(authentication.getName());
        model.addAttribute("nombre", anfitrion.getNombres());
        return "equipos";
    }

    @GetMapping("/anfitrion/equipos/registrar")
    public String registrarEquipoAnfitrionForm(Model model) {
        model.addAttribute("equipo", new Equipo());
        return "registrarEquipoAnfitrion";
    }

    @PostMapping("/anfitrion/equipos/registrar-equipo")
    public String registrarEquipoAnfitrion(@ModelAttribute Equipo equipo, RedirectAttributes redirectAttributes) {
        if(equipo.getFechaFuncacion().isAfter(LocalDate.now())){
            redirectAttributes.addFlashAttribute("fechaInvalida", true);
            return "redirect:/anfitrion/equipos/registrar";
        }
        if (equipo.getJugadores() != null) {
            for (Jugador jugador : equipo.getJugadores()) {
                jugador.setEquipo(equipo);
            }
        }
        if (equipoService.registrarEquipo(equipo)){
            redirectAttributes.addFlashAttribute("equipoRegistrado", true);
            return "redirect:/anfitrion/equipos/index";
        }
        redirectAttributes.addFlashAttribute("equipoRegistrado", false);
        return "redirect:/anfitrion/equipos/registrar";
    }

    @PostMapping("/anfitrion/equipos/eliminar-equipo/{id}")
    public String eliminarEquipo(@PathVariable(name = "id") Long id) {
        equipoService.eliminarPorId(id);
        return "redirect:/anfitrion/equipos/index";
    }

    @GetMapping("/anfitrion/equipos/editar-equipo/{id}")
    public String editarEquipo(@PathVariable(name = "id") Long id, Model model) {
        Equipo equipo = equipoService.obtenerPorId(id);
        model.addAttribute("equipo", equipo);
        return "registrarEquipoAnfitrion";
    }

    @PostMapping("/anfitrion/equipos/editar-equipo/{id}")
    public String editarEquipoAnfitrion(@PathVariable Long id, @ModelAttribute Equipo equipo) {
        equipoService.actualizarEquipo(id,equipo);
        return "redirect:/anfitrion/equipos/index";
    }

    @PostMapping("/anfitrion/equipos/eliminar-sancion/{id}")
    public String eliminarSancion(@PathVariable Long id) {
        equipoService.eliminarSancion(id);
        return "redirect:/anfitrion/equipos/index";
    }

    @PostMapping("/anfitrion/equipos/registrar-sancion")
    public String registrarSancion(
            @RequestParam(name = "idJugador") Long id,
            @RequestParam(name = "fechaSancion") LocalDate fechaSancion,
            @RequestParam(name = "tipo") String tipo,
            @RequestParam(name = "partidosSuspencion") int partidosSuspencion,
            @RequestParam(name = "observacion") String observacion,
            RedirectAttributes redirectAttributes
    ) {
        if(fechaSancion.isAfter(LocalDate.now())){
            System.out.println(fechaSancion.isAfter(LocalDate.now()));
            redirectAttributes.addFlashAttribute("fechaInvalida", true);
            return "redirect:/anfitrion/equipos/index";
        }

        Sancion sancion = new Sancion();

        sancion.setJugador(jugadorService.obtenerPorId(id));
        sancion.setFechaSancion(fechaSancion);
        sancion.setTipo(tipo);
        sancion.setObservacion(observacion);
        sancion.setPartidosSuspencion(partidosSuspencion);

        sancionService.registrarSancion(sancion);
        return "redirect:/anfitrion/equipos/index";
    }

    @PostMapping("/anfitrion/equipos/registrar-jugador")
    public String registrarJugador(
            @RequestParam(name = "idEquipo") Long idEquipo,
            @RequestParam(name = "fechaNacimiento") LocalDate fechaNacimiento,
            @RequestParam(name = "dorsal") Integer dorsal,
            @RequestParam(name = "nombre") String nombre,
            @RequestParam(name = "posicion") String posicion,
            RedirectAttributes redirectAttributes
    ) {
        Jugador jugador = new Jugador();

        jugador.setEquipo(equipoService.obtenerPorId(idEquipo));
        jugador.setDorsal(dorsal);
        jugador.setNombre(nombre);
        jugador.setPosicion(posicion);
        jugador.setFechaNacimiento(fechaNacimiento);

        jugadorService.registrarJugador(jugador);

        redirectAttributes.addFlashAttribute("jugadorRegistrado", true);
        return "redirect:/anfitrion/equipos/index";
    }

}
