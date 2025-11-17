package com.vicequiroz.backend_locurasdulces.dto;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
public class BoletaRequestDTO {
    private Long idUsuario;
    private String medioPago;
    private DireccionDTO direccion;
    private List<DetalleBoleta> detalles;
}