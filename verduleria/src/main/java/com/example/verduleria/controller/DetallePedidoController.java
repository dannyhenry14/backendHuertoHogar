package com.example.verduleria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.verduleria.models.entities.DetallePedido;
import com.example.verduleria.services.DetallePedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "*")
@RequestMapping("/api/detallePedido")
@RestController
@Tag(name = "Detalle de pedidos", description = "Líneas de cada pedido (producto y cantidad). Todos los endpoints exigen sesión")
public class DetallePedidoController {

    @Autowired
    private DetallePedidoService detallePedidoService;

    @Operation(summary = "Listar todos los detalles",
               description = "Requiere token. Devuelve los detalles de todos los pedidos.")
    @GetMapping("")
    public List<DetallePedido> obtenerTodosLosDetalles() {
        return detallePedidoService.obtenerTodo();
    }

    @Operation(summary = "Obtener un detalle por id",
               description = "Requiere token. Responde 404 si el detalle no existe.")
    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> obtenerDetallePorId(@PathVariable Long id) {
        DetallePedido detalle = detallePedidoService.obtenerPorId(id);
        if (detalle == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(detalle);
    }

    @Operation(summary = "Listar los detalles de un pedido",
               description = "Requiere token. Devuelve las líneas del pedido indicado.")
    @GetMapping("/pedido/{pedidoId}")
    public List<DetallePedido> obtenerDetallesPorPedido(@PathVariable Long pedidoId) {
        return detallePedidoService.obtenerPorPedido(pedidoId);
    }

    @Operation(summary = "Crear un detalle",
               description = "Requiere token. Responde 201 con el detalle creado o 400 si el detalle no es válido.")
    @PostMapping("")
    public ResponseEntity<DetallePedido> crearDetalle(@RequestBody DetallePedido detalle) {
        DetallePedido creado = detallePedidoService.guardar(detalle);
        if (creado == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Actualizar un detalle",
               description = "Requiere token. Responde 404 si el detalle no existe.")
    @PutMapping("/{id}")
    public ResponseEntity<DetallePedido> actualizarDetalle(@PathVariable Long id, @RequestBody DetallePedido detalle) {
        DetallePedido actualizado = detallePedidoService.actualizar(id, detalle);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Eliminar un detalle",
               description = "Requiere token. Responde 204 si se eliminó o 404 si no existe.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalle(@PathVariable Long id) {
        if (!detallePedidoService.eliminar(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}