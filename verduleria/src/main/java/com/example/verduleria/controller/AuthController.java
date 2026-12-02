package com.example.verduleria.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.verduleria.models.entities.Usuario;
import com.example.verduleria.models.request.LoginRequest;
import com.example.verduleria.models.response.AuthResponse;
import com.example.verduleria.services.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
@RestController
@Tag(name = "Autenticación", description = "Registro, inicio de sesión y renovación de tokens JWT")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "Registrar un cliente nuevo",
               description = "Crea un usuario con rol CLIENTE. Responde 409 si el correo o el RUN ya existen.")
    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrar(@RequestBody Usuario usuario) {
        if (!authService.registrar(usuario)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", "El correo o el RUN ya existen"));
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Usuario registrado"));
    }

    @Operation(summary = "Iniciar sesión",
               description = "Recibe correo y contraseña. Devuelve el token JWT, el rol y los datos del usuario. Responde 401 si las credenciales son incorrectas.")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse respuesta = authService.login(request);
        if (respuesta == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(respuesta);
    }

    @Operation(summary = "Renovar el token",
               description = "Requiere un token vigente en el encabezado Authorization. Devuelve un token nuevo con el rol actualizado desde la base de datos.")
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> renovar(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        AuthResponse respuesta = authService.renovar(authentication.getName());
        if (respuesta == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(respuesta);
    }

}