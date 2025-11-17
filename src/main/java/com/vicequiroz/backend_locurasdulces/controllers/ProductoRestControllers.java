package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Producto;
import com.vicequiroz.backend_locurasdulces.services.ProductoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Tag(
    name = "Productos",
    description = "Endpoints para gestionar los productos del sistema Locuras Dulces 🍫.<br>" +
                  "Permiten crear, listar, actualizar, eliminar y desactivar productos.")

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/productos")
public class ProductoRestControllers {

    @Autowired
    private ProductoServices productoServices;
//Crear Producto
@Operation(
        summary = "Crear nuevo producto",
        description = """
            Crea un nuevo producto y lo guarda en la base de datos.""")
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoServices.crear(producto);
        return ResponseEntity.ok(nuevoProducto);
    }

    //Obtener Producto por id
    @Operation(
        summary = "Obtener producto por ID",
        description = "Busca un producto específico mediante su ID. Devuelve error si el ID no existe.")
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id) {
        Producto producto = productoServices.obtenerId(id);
        return ResponseEntity.ok(producto);
    }

    //Listar Producto
    @Operation(
        summary = "Listar todos los productos",
        description = "Devuelve una lista completa de los productos registrados, incluyendo su stock, precio y categoría.")
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoServices.listarTodas();
        return ResponseEntity.ok(productos);
    }

    //Contar Productos
    @Operation(
        summary = "Contar productos en inventario",
        description = "Devuelve el número total de productos registrados en el sistema."
    )
    @GetMapping("/total")
    public ResponseEntity<Long> contarProductos() {
        long total = productoServices.contarProductos();
        return ResponseEntity.ok(total);
    }

    //Listar Productos con Stock Bajo
    @Operation(
        summary = "Listar productos con stock bajo",
        description = "Devuelve los productos que tienen menos de 5 unidades en stock."
    )
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Producto>> productosConStockBajo() {
        List<Producto> stockBajo = productoServices.listarStockBajo();
        return ResponseEntity.ok(stockBajo);
    }

    //Listar Productos Destacados
    @Operation(
        summary = "Listar productos destacados",
        description = "Devuelve los productos marcados como destacados para promoción en el frontend.")
    @GetMapping("/destacados")
    public ResponseEntity<List<Producto>> listarDestacados() {
        List<Producto> destacados = productoServices.listarDestacados();
        return ResponseEntity.ok(destacados);
    }

    //Eliminar Producto
    @Operation(
        summary = "Eliminar producto",
        description = "<b>Elimina definitivamente</b> un producto del sistema. ⚠️ Esta acción no se puede deshacer.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    //Actualizar Producto
    @Operation(
        summary = "Actualizar producto",
        description = "Permite modificar los datos de un producto existente, como nombre, descripción o stock.")
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoActualizado) {
        Producto producto = productoServices.actualizar(id, productoActualizado);
        return ResponseEntity.ok(producto);
    }

    //Desactivar Producto
    @Operation(
        summary = "Desactivar producto",
        description = "Desactiva temporalmente un producto, evitando que se muestre en el frontend.")
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Producto> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(productoServices.desactivar(id));
    }

    //Activar Producto
    @Operation(
        summary = "Activar producto", 
        description = "Reactiva un producto previamente desactivado, permitiendo que vuelva a mostrarse en el frontend.")
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Producto> activar(@PathVariable Long id) {
        return ResponseEntity.ok(productoServices.activar(id));
    }

    //SubirImagen
    @Operation(
    summary = "📸 Subir imagen de producto",
    description = """
        Permite subir una imagen al servidor desde el panel de administración.<br>
        El archivo se almacena en la carpeta <code>/uploads</code> del backend y se guarda la URL correspondiente para asociarla a un producto."""
    )
    @PostMapping("/upload")
    public ResponseEntity<String> subirImagen(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Archivo vacío");
        }

        try {
            String nombreArchivo = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path rutaArchivo = Paths.get("uploads").resolve(nombreArchivo).toAbsolutePath();
            Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

            String url = "http://localhost:8080/uploads/" + nombreArchivo;
            return ResponseEntity.ok(url);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al subir imagen");
        }
    }

}
