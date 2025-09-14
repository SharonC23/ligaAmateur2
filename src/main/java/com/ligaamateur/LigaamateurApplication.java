package com.ligaamateur;

import com.ligaamateur.config.enums.RolEnum;
import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.entity.Usuario;
import com.ligaamateur.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class LigaamateurApplication {

	public static void main(String[] args) {
		SpringApplication.run(LigaamateurApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        return args -> {
            if(usuarioRepository.findByemail("sharon@gmail.com") == null){
                Anfitrion anfitrion = new Anfitrion();
                anfitrion.setApellidos("Carrillo");
                anfitrion.setNombres("Sharon");
                anfitrion.setEmail("sharon@gmail.com");
                anfitrion.setRol(RolEnum.ANFITRION);
                anfitrion.setPassword(passwordEncoder.encode("1234"));
                anfitrion.setDireccion("Calle 130c #121");
                anfitrion.setCiudad("Bogota");
                anfitrion.setTelefonoContacto("3102356895");
                anfitrion.setCedula("1234567890");
                usuarioRepository.save(anfitrion);
            }
        };
    }
}
