package com.example.verduleria.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.verduleria.models.entities.Producto;
import com.example.verduleria.repositories.CategoriaRepository;
import com.example.verduleria.repositories.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Producto> obtenerTodo() {
        return productoRepository.findAll();
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public List<Producto> obtenerPorCategoria(Long categoriaId) {
        return productoRepository.findByCategoriaId(categoriaId);
    }

    public Producto guardar(Producto producto) {
        producto.setCategoria(categoriaRepository.findById(producto.getCategoria().getId()).orElse(null));
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto producto) {
        Producto existente = productoRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNombre(producto.getNombre());
        existente.setPrecio(producto.getPrecio());
        existente.setUnidad(producto.getUnidad());
        existente.setImagen(producto.getImagen());
        existente.setDescripcion(producto.getDescripcion());
        existente.setCategoria(categoriaRepository.findById(producto.getCategoria().getId()).orElse(null));
        return productoRepository.save(existente);
    }

    public boolean eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }
        productoRepository.deleteById(id);
        return true;
    }

}