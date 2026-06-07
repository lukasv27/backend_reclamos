package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String correo;
    private String contrasena;


public Usuario(Long  id, String correo, String contrasena) {
    this.id = id;
    this.correo = correo;
    this.contrasena = contrasena;
}
public Usuario() {
}

public Long  getId() {
    return id;
}


public void setId(Long  id) {
    this.id = id;
}


public String getCorreo() {
    return correo;
}


public void setCorreo(String correo) {
    this.correo = correo;
}


public String getContrasena() {
    return contrasena;
}


public void setContrasena(String contrasena) {
    this.contrasena = contrasena;
}

}
