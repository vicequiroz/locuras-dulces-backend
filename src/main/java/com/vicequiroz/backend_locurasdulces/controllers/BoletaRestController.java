package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.dto.BoletaRequestDTO;
import com.vicequiroz.backend_locurasdulces.dto.BoletaResponseDTO;
import com.vicequiroz.backend_locurasdulces.dto.ClienteSimpleDTO;
import com.vicequiroz.backend_locurasdulces.dto.DetalleBoletaDTO;
import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import com.vicequiroz.backend_locurasdulces.services.BoletaServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Boletas", description = "Endpoints para generar y consultar boletas de compra 🧾.")
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/boletas")
public class BoletaRestController {

    @Autowired
    private BoletaServices boletaServices;

    // -----------------------------
    // GENERAR BOLETA
    // -----------------------------
    @PostMapping
    @Operation(summary = "Generar boleta")
    public ResponseEntity<BoletaResponseDTO> generarBoleta(@RequestBody BoletaRequestDTO request) {

        Boleta boleta = boletaServices.generarBoleta(
                request.getIdUsuario(),
                request.getDetalles(),
                request.getMedioPago());

        return ResponseEntity.ok(mapBoletaToDTO(boleta));
    }

    // -----------------------------
    // LISTAR BOLETAS DE UN CLIENTE
    // -----------------------------
    @GetMapping("/cliente/{idCliente}")
    @Operation(summary = "Listar boletas por cliente")
    public ResponseEntity<List<BoletaResponseDTO>> listar(@PathVariable Long idCliente) {

        List<BoletaResponseDTO> dtos = boletaServices.listarBoletasCliente(idCliente)
                .stream()
                .map(this::mapBoletaToDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // -----------------------------
    // LISTAR DETALLES DE UNA BOLETA
    // -----------------------------
    @GetMapping("/{idBoleta}/detalles")
    @Operation(summary = "Listar detalles de una boleta")
    public ResponseEntity<List<DetalleBoletaDTO>> detalles(@PathVariable Long idBoleta) {

        List<DetalleBoletaDTO> dtos = boletaServices.listarDetallesBoleta(idBoleta)
                .stream()
                .map(this::mapDetalleToDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // -----------------------------
    // OBTENER UNA BOLETA COMPLETA
    // -----------------------------
    @GetMapping("/{id}")
    @Operation(summary = "Obtener una boleta")
    public ResponseEntity<BoletaResponseDTO> obtener(@PathVariable Long id) {
        Boleta boleta = boletaServices.obtenerBoleta(id);
        return ResponseEntity.ok(mapBoletaToDTO(boleta));
    }

    // -----------------------------
    // LISTAR TODAS LAS BOLETAS
    // -----------------------------
    @GetMapping
    @Operation(summary = "Listar todas las boletas")
    public ResponseEntity<List<BoletaResponseDTO>> listarTodas() {

        List<BoletaResponseDTO> dtos = boletaServices.listarTodas()
                .stream()
                .map(this::mapBoletaToDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // ===================================================================
    // ============================ MAPPERS ==============================
    // ===================================================================

    private DetalleBoletaDTO mapDetalleToDTO(DetalleBoleta detalle) {
        DetalleBoletaDTO dto = new DetalleBoletaDTO();

        // Acomodamos a tu DTO: idProducto, nombreProducto, precioUnitario, subtotal,
        // cantidad
        if (detalle.getProducto() != null) {
            dto.setIdProducto(detalle.getProducto().getId());
            dto.setProductoNombre(detalle.getProducto().getNombre());
        } else {
            dto.setIdProducto(null);
            dto.setProductoNombre(null);
        }

        dto.setCantidad(detalle.getCantidad());
        dto.setPrecioUnitario(detalle.getPrecioUnitario());
        dto.setSubtotal(detalle.getSubtotal());

        return dto;
    }

    private BoletaResponseDTO mapBoletaToDTO(Boleta boleta) {

        BoletaResponseDTO dto = new BoletaResponseDTO();
        dto.setIdBoleta(boleta.getIdBoleta());
        dto.setFecha(boleta.getFecha());
        dto.setTotal(boleta.getTotal());
        dto.setTotalAfecto(boleta.getTotalAfecto());
        dto.setIva(boleta.getIva());
        dto.setMedioPago(boleta.getMedioPago());

        // ========================
        // MAPEAR CLIENTE COMPLETO
        // ========================
        if (boleta.getCliente() != null) {
            ClienteSimpleDTO clienteDTO = new ClienteSimpleDTO();
            clienteDTO.setId(boleta.getCliente().getId());
            clienteDTO.setNombre(boleta.getCliente().getNombre());
            clienteDTO.setApellido(boleta.getCliente().getApellido());
            dto.setCliente(clienteDTO);
        } else {
            dto.setCliente(null);
        }

        // ========================
        // DETALLES
        // ========================
        dto.setDetalles(
                boleta.getDetalles() == null
                        ? List.of()
                        : boleta.getDetalles().stream()
                                .map(this::mapDetalleToDTO)
                                .collect(Collectors.toList()));

        return dto;
    }

}
