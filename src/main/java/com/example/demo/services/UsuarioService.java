package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public Usuario loginUsuario(Usuario usuario){

        if(usuario.getCorreo() == null || usuario.getCorreo().trim().isEmpty()){
            throw new RuntimeException("el correo no puede estar vacio");
        }
        if(usuario.getContrasena() == null || usuario.getContrasena().trim().isEmpty()){
            throw new RuntimeException("la contraseña no puede estar vacia");
        }
        return usuarioRepository.findByCorreo(usuario.getCorreo());
    }

    public Usuario obtenerUsuarioPorCorreo(String correo){
        return usuarioRepository.findByCorreo(correo);
    }

}
