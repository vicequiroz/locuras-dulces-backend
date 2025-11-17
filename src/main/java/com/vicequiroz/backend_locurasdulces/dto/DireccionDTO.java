package com.vicequiroz.backend_locurasdulces.dto;

import lombok.Data;

@Data
public class DireccionDTO {
    private String calle;
    private String numero;
    private String comuna;
    private String region;
    private String referencia;
}