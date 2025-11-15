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
    description = "Endpoints para consultar y administrar los detalles de cada boleta 🧾."
)
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/detalles-boleta")
public class DetalleBoletaRestController {

    @Autowired
    private DetalleBoletaServices detalleBoletaServices;

    @Operation(
        summary = "Obtener detalle por ID",
        description = "Devuelve un detalle específico de boleta."
    )
    @GetMapping("/{id}")
    public ResponseEntity<DetalleBoleta> obtenerDetalle(@PathVariable Long id) {
        DetalleBoleta detalle = detalleBoletaServices.obtenerId(id);
        return ResponseEntity.ok(detalle);
    }

    @Operation(
        summary = "Listar todos los detalles",
        description = "Devuelve todos los detalles de boleta registrados en el sistema."
    )
    @GetMapping
    public ResponseEntity<List<DetalleBoleta>> listarTodos() {
        List<DetalleBoleta> detalles = detalleBoletaServices.listarTodos();
        return ResponseEntity.ok(detalles);
    }

    @Operation(
        summary = "Eliminar detalle de boleta",
        description = "Elimina un detalle específico. ⚠️ Acción irreversible."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleBoletaServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}