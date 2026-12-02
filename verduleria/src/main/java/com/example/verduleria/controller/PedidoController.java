package com.example.verduleria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.verduleria.models.entities.Pedido;
import com.example.verduleria.services.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "*")
@RequestMapping("/api/pedido")
@RestController
@Tag(name = "Pedidos", description = "Gestión de pedidos. Un usuario con sesión puede crear pedidos y ver los suyos; el resto es solo ADMIN")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Operation(summary = "Listar todos los pedidos",
               description = "Solo ADMIN. Devuelve los pedidos de todos los usuarios.")
    @GetMapping("")
    public List<Pedido> obtenerTodosLosPedidos() {
        return pedidoService.obtenerTodo();
    }

    @Operation(summary = "Listar mis pedidos",
               description = "Requiere token. Devuelve solo los pedidos del usuario dueño del token.")
    @GetMapping("/mis-pedidos")
    public List<Pedido> obtenerMisPedidos(Authentication auth) {
        return pedidoService.obtenerPorCorreo(auth.getName());
    }

    @Operation(summary = "Obtener un pedido por id",
               description = "Solo ADMIN. Responde 404 si el pedido no existe.")
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPedidoPorId(@PathVariable Long id) {
        Pedido pedido = pedidoService.obtenerPorId(id);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pedido);
    }

    @Operation(summary = "Crear un pedido",
               description = "Requiere token. Responde 201 con el pedido creado o 400 si el pedido no es válido.")
    @PostMapping("")
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido pedido) {
        Pedido creado = pedidoService.guardar(pedido);
        if (creado == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Actualizar un pedido",
               description = "Solo ADMIN. Responde 404 si el pedido no existe.")
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(@PathVariable Long id, @RequestBody Pedido pedido) {
        Pedido actualizado = pedidoService.actualizar(id, pedido);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Eliminar un pedido",
               description = "Solo ADMIN. Responde 204 si se eliminó o 404 si no existe.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        if (!pedidoService.eliminar(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}