package com.example.verduleria.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.verduleria.models.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoriaId(Long categoriaId);

}