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

import com.example.verduleria.models.entities.Producto;
import com.example.verduleria.services.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "*")
@RequestMapping("/api/producto")
@RestController
@Tag(name = "Productos", description = "CRUD de productos. Leer es público; crear, editar y eliminar exigen rol ADMIN")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Operation(summary = "Listar todos los productos",
               description = "Público. Devuelve la lista completa de productos con su categoría.")
    @GetMapping("")
    public List<Producto> obtenerTodosLosProductos() {
        return productoService.obtenerTodo();
    }

    @Operation(summary = "Obtener un producto por id",
               description = "Público. Responde 404 si el producto no existe.")
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id) {
        Producto producto = productoService.obtenerPorId(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(producto);
    }

    @Operation(summary = "Listar productos de una categoría",
               description = "Público. Devuelve los productos que pertenecen a la categoría indicada.")
    @GetMapping("/categoria/{categoriaId}")
    public List<Producto> obtenerProductosPorCategoria(@PathVariable Long categoriaId) {
        return productoService.obtenerPorCategoria(categoriaId);
    }

    @Operation(summary = "Crear un producto",
               description = "Solo ADMIN. Todos los campos son obligatorios y la categoría se envía como objeto con su id. Responde 201 con el producto creado.")
    @PostMapping("")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(producto));
    }

    @Operation(summary = "Actualizar un producto",
               description = "Solo ADMIN. Reemplaza los datos del producto indicado. Responde 404 si no existe.")
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        Producto actualizado = productoService.actualizar(id, producto);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Eliminar un producto",
               description = "Solo ADMIN. Responde 204 si se eliminó o 404 si no existe.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        if (!productoService.eliminar(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}