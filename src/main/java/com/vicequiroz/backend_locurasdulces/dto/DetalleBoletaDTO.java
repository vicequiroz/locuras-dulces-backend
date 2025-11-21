package com.vicequiroz.backend_locurasdulces.dto;

import lombok.Data;

@Data
public class DetalleBoletaDTO {
    private Long idProducto;
    private String productoNombre;
    private Long precioUnitario;
    private Long subtotal;
    private Integer cantidad;
}

