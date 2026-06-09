package com.examen.api.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.examen.api.backend.model.Usuario;
import com.examen.api.backend.repository.UsuarioRepository;

@Configuration
public class DataInitializer {
    
    @Bean
    public CommandLineRunner cargarUsuarios(UsuarioRepository repository, PasswordEncoder encoder) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(
                    new Usuario(null, "admin", encoder.encode("admin"))
                );
            }
        };
    }

}
