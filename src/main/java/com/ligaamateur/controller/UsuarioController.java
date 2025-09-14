package com.ligaamateur.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsuarioController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/jugador")
    public String jugador() {
        return "jugador";
    }

    

}
