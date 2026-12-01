package com.example.verduleria.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.verduleria.models.entities.Usuario;
import com.example.verduleria.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodo() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo.trim().toLowerCase()).orElse(null);
    }

    public Usuario guardar(Usuario usuario) {
        usuario.setCorreo(usuario.getCorreo().trim().toLowerCase());
        usuario.setRun(usuario.getRun().trim().toUpperCase());
        if (usuario.getTipo() == null || usuario.getTipo().isBlank()) {
            usuario.setTipo("cliente");
        }
        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDate.now());
        }
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(Long id, Usuario usuario) {
        Usuario existente = usuarioRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setTipo(usuario.getTipo());
        existente.setNombre(usuario.getNombre());
        existente.setApellidos(usuario.getApellidos());
        existente.setRun(usuario.getRun().trim().toUpperCase());
        existente.setCorreo(usuario.getCorreo().trim().toLowerCase());
        if (usuario.getContrasena() != null && !usuario.getContrasena().isBlank()) {
            existente.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        }
        existente.setFechaNacimiento(usuario.getFechaNacimiento());
        existente.setDireccion(usuario.getDireccion());
        existente.setRegion(usuario.getRegion());
        existente.setComuna(usuario.getComuna());
        return usuarioRepository.save(existente);
    }

    public boolean eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            return false;
        }
        usuarioRepository.deleteById(id);
        return true;
    }

}