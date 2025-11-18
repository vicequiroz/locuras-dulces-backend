package com.vicequiroz.backend_locurasdulces.dto;

import lombok.Data;

@Data
public class DetalleBoletaDTO {
    private Long idProducto;
    private Integer cantidad;
    private Long precio_unitario;
}
