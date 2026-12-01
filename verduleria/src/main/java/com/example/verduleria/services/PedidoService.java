package com.example.verduleria.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.verduleria.models.entities.DetallePedido;
import com.example.verduleria.models.entities.Pedido;
import com.example.verduleria.models.entities.Usuario;
import com.example.verduleria.repositories.DetallePedidoRepository;
import com.example.verduleria.repositories.PedidoRepository;
import com.example.verduleria.repositories.UsuarioRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Pedido> obtenerTodo() {
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    public List<Pedido> obtenerPorCorreo(String correo) {
        return pedidoRepository.findByUsuarioCorreoOrderByIdDesc(correo);
    }

    public Pedido guardar(Pedido pedido) {
        Usuario usuario = usuarioRepository.findById(pedido.getUsuario().getId()).orElse(null);
        if (usuario == null) {
            return null;
        }
        pedido.setUsuario(usuario);
        pedido.setFecha(LocalDate.now());
        return pedidoRepository.save(pedido);
    }

    public Pedido actualizar(Long id, Pedido pedido) {
        Pedido existente = pedidoRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        if (pedido.getDireccion() != null) {
            existente.setDireccion(pedido.getDireccion());
        }
        if (pedido.getRegion() != null) {
            existente.setRegion(pedido.getRegion());
        }
        if (pedido.getComuna() != null) {
            existente.setComuna(pedido.getComuna());
        }
        return pedidoRepository.save(existente);
    }

    public boolean eliminar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            return false;
        }
        List<DetallePedido> detalles = detallePedidoRepository.findByPedidoId(id);
        detallePedidoRepository.deleteAll(detalles);
        pedidoRepository.deleteById(id);
        return true;
    }

}