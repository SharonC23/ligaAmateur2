package com.ligaamateur.service;

import com.ligaamateur.entity.Usuario;
import com.ligaamateur.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    public Usuario obtenerPorEmail(String email){
        return usuarioRepository.findByemail(email);
    }
}
