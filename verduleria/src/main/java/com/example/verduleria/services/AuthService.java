package com.example.verduleria.services;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.verduleria.models.entities.Usuario;
import com.example.verduleria.models.request.LoginRequest;
import com.example.verduleria.models.response.AuthResponse;
import com.example.verduleria.repositories.UsuarioRepository;
import com.example.verduleria.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public boolean registrar(Usuario usuario) {
        String correo = usuario.getCorreo().trim().toLowerCase();
        String run = usuario.getRun().trim().toUpperCase();
        if (usuarioRepository.existsByCorreo(correo) || usuarioRepository.existsByRun(run)) {
            return false;
        }
        usuario.setCorreo(correo);
        usuario.setRun(run);
        usuario.setTipo("cliente");
        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDate.now());
        }
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        usuarioRepository.save(usuario);
        return true;
    }

    public AuthResponse login(LoginRequest request) {
        if (request == null || request.getCorreo() == null || request.getContrasena() == null) {
            return null;
        }
        String correo = request.getCorreo().trim().toLowerCase();
        Usuario usuario = usuarioRepository.findByCorreo(correo).orElse(null);
        if (usuario == null || !passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
            return null;
        }
        return construirRespuesta(usuario);
    }

    public AuthResponse renovar(String correo) {
        if (correo == null) {
            return null;
        }
        return usuarioRepository.findByCorreo(correo.trim().toLowerCase())
                .map(this::construirRespuesta)
                .orElse(null);
    }

    private AuthResponse construirRespuesta(Usuario usuario) {
        String rol = usuario.getTipo().trim().toUpperCase();
        String token = jwtService.generarToken(usuario.getCorreo(), rol);
        return new AuthResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellidos(),
                usuario.getCorreo(),
                token,
                "Bearer",
                rol,
                jwtService.getExpiracionSegundos());
    }

}