package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import com.vicequiroz.backend_locurasdulces.services.DetalleBoletaServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
    name = "Detalles de Boleta",
    description = "Endpoints para consultar y administrar los detalles de cada boleta."
)
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/detalles-boleta")
public class DetalleBoletaRestController {

    @Autowired
    private DetalleBoletaServices detalleBoletaServices;

    @Operation(summary = "Obtener detalle por ID")
    @GetMapping("/{id}")
    public ResponseEntity<DetalleBoleta> obtenerDetalle(@PathVariable Long id) {
        return ResponseEntity.ok(detalleBoletaServices.obtenerId(id));
    }

    @Operation(summary = "Listar todos los detalles")
    @GetMapping
    public ResponseEntity<List<DetalleBoleta>> listarTodos() {
        return ResponseEntity.ok(detalleBoletaServices.listarTodos());
    }

    @Operation(summary = "Listar detalles por ID de boleta")
    @GetMapping("/boleta/{idBoleta}")
    public ResponseEntity<List<DetalleBoleta>> listarPorBoleta(@PathVariable Long idBoleta) {
        return ResponseEntity.ok(detalleBoletaServices.listarPorBoleta(idBoleta));
    }

    @Operation(summary = "Eliminar detalle")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleBoletaServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
