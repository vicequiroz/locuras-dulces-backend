package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.dto.BoletaRequestDTO;
import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import com.vicequiroz.backend_locurasdulces.services.BoletaServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
    name = "Boletas",
    description = "Endpoints para generar y consultar boletas de compra 🧾.<br>" +
                  "Incluyen cálculo de IVA, medio de pago y detalles por cliente."
)
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/boletas")
public class BoletaRestController {

    @Autowired
    private BoletaServices boletaServices;

    @Operation(
        summary = "Generar boleta de compra",
        description = "Recibe el ID del cliente, los productos comprados y el medio de pago. Calcula IVA y guarda la boleta."
    )
    @PostMapping
    public ResponseEntity<Boleta> generarBoleta(@RequestBody BoletaRequestDTO request) {
        System.out.println("BoletaRequestDTO recibido: " + request); 
        Boleta boleta = boletaServices.generarBoleta(
            request.getIdUsuario(),
            request.getDetalles(),
            request.getMedioPago()
            // Si más adelante quieres guardar la dirección, puedes pasar request.getDireccion()
        );
        return ResponseEntity.ok(boleta);
    }

    @Operation(
        summary = "Obtener boleta por ID",
        description = "Devuelve una boleta específica con sus totales e IVA."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Boleta> obtenerBoleta(@PathVariable Long id) {
        Boleta boleta = boletaServices.obtenerBoleta(id);
        return ResponseEntity.ok(boleta);
    }

    @Operation(
        summary = "Listar boletas de un cliente",
        description = "Devuelve todas las boletas asociadas al cliente autenticado."
    )
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Boleta>> listarBoletasCliente(@PathVariable Long idCliente) {
        List<Boleta> boletas = boletaServices.listarBoletasCliente(idCliente);
        return ResponseEntity.ok(boletas);
    }

    @Operation(
        summary = "Listar detalles de una boleta",
        description = "Devuelve los productos comprados en una boleta específica."
    )
    @GetMapping("/{idBoleta}/detalles")
    public ResponseEntity<List<DetalleBoleta>> listarDetalles(@PathVariable Long idBoleta) {
        List<DetalleBoleta> detalles = boletaServices.listarDetallesBoleta(idBoleta);
        return ResponseEntity.ok(detalles);
    }
}