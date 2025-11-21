package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.dto.BoletaRequestDTO;
import com.vicequiroz.backend_locurasdulces.dto.BoletaResponseDTO;
import com.vicequiroz.backend_locurasdulces.dto.DetalleBoletaDTO;
import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import com.vicequiroz.backend_locurasdulces.services.BoletaServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(
    name = "Boletas",
    description = "Endpoints para generar y consultar boletas de compra 🧾."
)
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/boletas")
public class BoletaRestController {

    @Autowired
    private BoletaServices boletaServices;

    @PostMapping
    @Operation(summary = "Generar boleta")
    public ResponseEntity<BoletaResponseDTO> generarBoleta(@RequestBody BoletaRequestDTO request) {

        Boleta boleta = boletaServices.generarBoleta(
                request.getIdUsuario(),
                request.getDetalles(),
                request.getMedioPago()
        );

        return ResponseEntity.ok(mapBoletaToDTO(boleta));
    }

    @GetMapping("/cliente/{idCliente}")
    @Operation(summary = "Listar boletas por cliente")
    public ResponseEntity<List<BoletaResponseDTO>> listar(@PathVariable Long idCliente) {

        List<BoletaResponseDTO> dtos = boletaServices.listarBoletasCliente(idCliente)
                .stream()
                .map(this::mapBoletaToDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{idBoleta}/detalles")
    @Operation(summary = "Listar detalles de una boleta")
    public ResponseEntity<List<DetalleBoletaDTO>> detalles(@PathVariable Long idBoleta) {

        List<DetalleBoletaDTO> dtos = boletaServices.listarDetallesBoleta(idBoleta)
                .stream()
                .map(d -> {
                    DetalleBoletaDTO dto = new DetalleBoletaDTO();
                    dto.setIdProducto(d.getProducto().getId());
                    dto.setCantidad(d.getCantidad());
                    return dto;
                }).collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una boleta")
    public ResponseEntity<BoletaResponseDTO> obtener(@PathVariable Long id) {
        Boleta boleta = boletaServices.obtenerBoleta(id);
        return ResponseEntity.ok(mapBoletaToDTO(boleta));
    }

    // MAPPER
    private BoletaResponseDTO mapBoletaToDTO(Boleta boleta) {

        BoletaResponseDTO dto = new BoletaResponseDTO();
        dto.setIdBoleta(boleta.getIdBoleta());
        dto.setFecha(boleta.getFecha());
        dto.setTotal(boleta.getTotal());
        dto.setTotalAfecto(boleta.getTotalAfecto());
        dto.setIva(boleta.getIva());
        dto.setMedioPago(boleta.getMedioPago());
        dto.setClienteId(boleta.getCliente().getId());

        dto.setDetalles(
                boleta.getDetalles().stream().map(det -> {
                    DetalleBoletaDTO d = new DetalleBoletaDTO();
                    d.setIdProducto(det.getProducto().getId());
                    d.setCantidad(det.getCantidad());
                    return d;
                }).collect(Collectors.toList())
        );

        return dto;
    }
}
