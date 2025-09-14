package com.ligaamateur.service;

import com.ligaamateur.config.enums.RolEnum;
import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.repository.AnfitrionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AnfitrionService {

    @Autowired
    AnfitrionRepository anfitrionRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public Anfitrion encontrarPorEmail(String email){
        return anfitrionRepository.findByemail(email);
    }

    public void registrarAnfitrion(Anfitrion anfitrion){
        anfitrion.setPassword(passwordEncoder.encode(anfitrion.getPassword()));
        anfitrion.setRol(RolEnum.ANFITRION);
        anfitrionRepository.save(anfitrion);
    }
}
