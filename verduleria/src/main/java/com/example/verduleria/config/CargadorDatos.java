package com.example.verduleria.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.verduleria.models.entities.Categoria;
import com.example.verduleria.models.entities.Producto;
import com.example.verduleria.models.entities.Usuario;
import com.example.verduleria.repositories.CategoriaRepository;
import com.example.verduleria.repositories.ProductoRepository;
import com.example.verduleria.repositories.UsuarioRepository;

@Component
public class CargadorDatos implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() == 0) {
            cargarCategorias();
        }
        if (productoRepository.count() == 0) {
            cargarProductos();
        }
        if (usuarioRepository.count() == 0) {
            cargarAdministrador();
        }
    }

    private void cargarCategorias() {
        String[] nombres = {
            "Frutas Frescas",
            "Verduras Orgánicas",
            "Productos Orgánicos",
            "Productos Lácteos"
        };
        for (String nombre : nombres) {
            Categoria categoria = new Categoria();
            categoria.setNombre(nombre);
            categoriaRepository.save(categoria);
        }
    }

    private void cargarProductos() {
        crearProducto("Manzanas Fuji", 1200, "kilo", "Frutas Frescas", "/imagenes/manzana.jpg",
                "Manzanas Fuji frescas y naturales, ideales para disfrutar en cualquier momento del día.");
        crearProducto("Naranjas Valencia", 1000, "kilo", "Frutas Frescas", "/imagenes/naranja.png",
                "Naranjas Valencia frescas y jugosas, perfectas para consumir directamente o preparar jugos.");
        crearProducto("Plátanos Cavendish", 800, "kilo", "Frutas Frescas", "/imagenes/platano.png",
                "Plátanos Cavendish frescos y naturales, ideales para acompañar desayunos y colaciones.");
        crearProducto("Zanahorias Orgánicas", 900, "kilo", "Verduras Orgánicas", "/imagenes/zanahoria.png",
                "Zanahorias orgánicas frescas, ideales para ensaladas, comidas y preparaciones saludables.");
        crearProducto("Espinacas Frescas", 700, "bolsa 500g", "Verduras Orgánicas", "/imagenes/espinaca.jpg",
                "Espinacas frescas, perfectas para ensaladas, tortillas y diferentes preparaciones.");
        crearProducto("Pimientos Tricolores", 1500, "kilo", "Verduras Orgánicas", "/imagenes/pimientos.jpg",
                "Pimientos tricolores frescos, ideales para ensaladas, guisos y diferentes recetas.");
        crearProducto("Miel Orgánica", 5000, "frasco 500g", "Productos Orgánicos", "/imagenes/miel.png",
                "Miel orgánica natural, presentada en un práctico frasco de 500 gramos.");
        crearProducto("Quinua Orgánica", 3200, "kilo", "Productos Orgánicos", "/imagenes/quinoa.png",
                "Quinua orgánica de excelente calidad, ideal para acompañar diferentes comidas.");
        crearProducto("Leche Entera", 1200, "litro", "Productos Lácteos", "/imagenes/leche.png",
                "Leche entera fresca, ideal para desayunos, preparaciones y consumo diario.");
    }

    private void crearProducto(String nombre, int precio, String unidad,
                               String nombreCategoria, String imagen, String descripcion) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setUnidad(unidad);
        producto.setImagen(imagen);
        producto.setDescripcion(descripcion);
        producto.setCategoria(categoriaRepository.findByNombre(nombreCategoria).orElse(null));
        productoRepository.save(producto);
    }

    private void cargarAdministrador() {
        Usuario admin = new Usuario();
        admin.setTipo("admin");
        admin.setNombre("Administrador");
        admin.setApellidos("HuertoHogar");
        admin.setRun("11111111-1");
        admin.setCorreo("admin@huertohogar.cl");
        admin.setContrasena(passwordEncoder.encode("Admin1234"));
        admin.setFechaNacimiento(LocalDate.of(1990, 1, 1));
        admin.setFechaRegistro(LocalDate.now());
        usuarioRepository.save(admin);
    }

}