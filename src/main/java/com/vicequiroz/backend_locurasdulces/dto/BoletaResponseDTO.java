package com.vicequiroz.backend_locurasdulces.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BoletaResponseDTO {
    private Long idBoleta;
    private LocalDate fecha;
    private Long total;         // Total con IVA incluido
    private Long totalAfecto;   // Total sin IVA
    private Long iva;           // IVA calculado (19%)
    private String medioPago;
    private Long clienteId;
    private ClienteSimpleDTO cliente;      
    private List<DetalleBoletaDTO> detalles;
}

