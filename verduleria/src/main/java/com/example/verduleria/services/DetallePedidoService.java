package com.example.verduleria.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.verduleria.models.entities.DetallePedido;
import com.example.verduleria.models.entities.Pedido;
import com.example.verduleria.models.entities.Producto;
import com.example.verduleria.repositories.DetallePedidoRepository;
import com.example.verduleria.repositories.PedidoRepository;
import com.example.verduleria.repositories.ProductoRepository;

@Service
public class DetallePedidoService {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<DetallePedido> obtenerTodo() {
        return detallePedidoRepository.findAll();
    }

    public DetallePedido obtenerPorId(Long id) {
        return detallePedidoRepository.findById(id).orElse(null);
    }

    public List<DetallePedido> obtenerPorPedido(Long pedidoId) {
        return detallePedidoRepository.findByPedidoId(pedidoId);
    }

    public DetallePedido guardar(DetallePedido detalle) {
        Pedido pedido = pedidoRepository.findById(detalle.getPedido().getId()).orElse(null);
        Producto producto = productoRepository.findById(detalle.getProducto().getId()).orElse(null);
        if (pedido == null || producto == null) {
            return null;
        }
        detalle.setPedido(pedido);
        detalle.setProducto(producto);
        detalle.setPrecioUnitario(producto.getPrecio());
        return detallePedidoRepository.save(detalle);
    }

    public DetallePedido actualizar(Long id, DetallePedido detalle) {
        DetallePedido existente = detallePedidoRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        Pedido pedido = pedidoRepository.findById(detalle.getPedido().getId()).orElse(null);
        Producto producto = productoRepository.findById(detalle.getProducto().getId()).orElse(null);
        if (pedido == null || producto == null) {
            return null;
        }
        existente.setPedido(pedido);
        existente.setProducto(producto);
        existente.setCantidad(detalle.getCantidad());
        existente.setPrecioUnitario(producto.getPrecio());
        return detallePedidoRepository.save(existente);
    }

    public boolean eliminar(Long id) {
        if (!detallePedidoRepository.existsById(id)) {
            return false;
        }
        detallePedidoRepository.deleteById(id);
        return true;
    }

}