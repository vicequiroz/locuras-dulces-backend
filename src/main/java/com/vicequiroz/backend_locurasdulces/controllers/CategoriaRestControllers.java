package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Categoria;
import com.vicequiroz.backend_locurasdulces.services.CategoriaServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(
    name = "Categorías",
    description = "Endpoints para la administración de categorías de productos 🏷️.<br>" +
                  "Permite crear, listar, actualizar y eliminar categorías.")

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/categorias")
public class CategoriaRestControllers {

    @Autowired
    private CategoriaServices categoriaServices;

    //Crear Nueva Categoria
    @Operation(
        summary = "Crear nueva categoría",
        description = "Registra una nueva categoría en el sistema.")
    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(@RequestBody Categoria categoria) {
        Categoria nuevaCategoria = categoriaServices.crear(categoria);
        return ResponseEntity.ok(nuevaCategoria);
    }

    //Obtener por ID
    @Operation(
        summary = "Obtener categoría por ID",
        description = "Busca una categoría específica por su ID.")
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerCategoriaPorId(@PathVariable Long id) {
        Categoria categoria = categoriaServices.obtenerId(id);
        return ResponseEntity.ok(categoria);
    }

    //Lista Categorias
    @Operation(
        summary = "Listar todas las categorías",
        description = "Devuelve una lista con todas las categorías registradas.")
    @GetMapping
    public ResponseEntity<List<Categoria>> listarCategorias() {
        List<Categoria> categorias = categoriaServices.listarTodas();
        return ResponseEntity.ok(categorias);
    }

    //Eliminar Categoria
    @Operation(
        summary = "Eliminar categoría",
        description = "Elimina una categoría del sistema. ⚠️ Asegúrate de que no tenga productos asociados.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        categoriaServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    //Actualizar Categoria
    @Operation(
        summary = "Actualizar categoría",
        description = "Permite modificar el nombre de una categoría existente.")
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizarCategoria(@PathVariable Long id, @RequestBody Categoria categoriaActualizada) {
        Categoria categoria = categoriaServices.actualizar(id, categoriaActualizada);
        return ResponseEntity.ok(categoria);
    }
}
