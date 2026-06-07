package com.example.demo.services;

import com.example.demo.dto.LoginRequest;
import com.example.demo.model.JwtUtil;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public String login(LoginRequest request) {

        if (request.getCorreo() == null || request.getCorreo().trim().isEmpty()) {
            throw new RuntimeException("El correo no puede estar vacío");
        }

        if (request.getContrasena() == null || request.getContrasena().trim().isEmpty()) {
            throw new RuntimeException("La contraseña no puede estar vacía");
        }

        Usuario user = usuarioRepository.findByCorreo(request.getCorreo());

        if (user == null) {
            throw new RuntimeException("Usuario no existe");
        }

        if (!user.getContrasena().equals(request.getContrasena())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return JwtUtil.generateToken(user.getCorreo());
    }
}