package com.ligaamateur.controller;

import com.ligaamateur.entity.Anfitrion;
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

@Controller
@RequestMapping("/anfitrion/dashboard")
public class AnfitrionController {

    @Autowired
    EquipoService equipoService;

    @Autowired
    AnfitrionService anfitrionService;

    @Autowired
    PartidoService partidoService;


    @GetMapping("/index")
    public String anfitrion(Model model, Authentication authentication) {
        Anfitrion anfitrion = anfitrionService.encontrarPorEmail(authentication.getName());
        model.addAttribute("nombre", anfitrion.getNombres());
        model.addAttribute("paginaActual", "dashboard");
        model.addAttribute("equiposInscritos", equipoService.contarEquiposInscritos());
        model.addAttribute("partidos", partidoService.obtenerPartidosOrdenadosPorFechaYHora());
        return "anfitrion";
    }

    @PostMapping("/registrar-anfitrion")
    public String registrarAnfitrion(@ModelAttribute Anfitrion anfitrion, BindingResult bindingResult, RedirectAttributes redirectAttributes) {

        anfitrionService.registrarAnfitrion(anfitrion);
        redirectAttributes.addFlashAttribute("registroExitoso", true);
        return "redirect:/anfitrion/dashboard/index";
    }

    @GetMapping("/registrar-anfitrion")
    public String registrarAnfitrion(Model model, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("registrar", true);
        return "redirect:/anfitrion/dashboard/index";
    }

    @PostMapping("/agregar-resultado")
    public String registrarResultados(@RequestParam(name = "idPartido") Long id, @RequestParam(name = "resultadoA") Integer resultadoA, @RequestParam(name = "resultadoB") Integer resultadoB){
        partidoService.registrarResultadoPartido(id, resultadoA, resultadoB);
        return "redirect:/anfitrion/dashboard/index";
    }
}
