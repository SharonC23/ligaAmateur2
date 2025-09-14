package com.ligaamateur.controller;

import com.ligaamateur.entity.CodigoRegistro;
import com.ligaamateur.entity.Usuario;
import com.ligaamateur.service.CodigoRegistroService;
import com.ligaamateur.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/anfitrion/dashboard")
public class CodigoController {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    CodigoRegistroService codigoRegistroService;

    @PostMapping("/generar-codigo")
    public String generarCodigo(Authentication auth, RedirectAttributes redirectAttributes) {
        Usuario anfitrion = usuarioService.obtenerPorEmail(auth.getName());
        CodigoRegistro codigo = codigoRegistroService.generarCodigo(anfitrion);
        redirectAttributes.addFlashAttribute("codigo", codigo.getCodigo());
        return "redirect:/anfitrion/dashboard/index";
    }
}
