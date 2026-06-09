package com.examen.api.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examen.api.backend.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public boolean validarCredenciales(String usuario, String password) {
        return usuarioRepository
            .findByUsuario(usuario)
            .map(user -> passwordEncoder.matches(password, user.getPassword()))
            .orElse(false);
    }

}
