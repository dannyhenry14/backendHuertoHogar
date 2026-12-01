package com.example.verduleria.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private Long id;
    private String nombre;
    private String apellidos;
    private String correo;
    private String token;
    private String tipo;
    private String rol;
    private long expiraEn;

}