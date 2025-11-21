package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.dto.DetalleBoletaDTO;
import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;

import java.util.List;

public interface BoletaServices {

    Boleta generarBoleta(Long idUsuario, List<DetalleBoletaDTO> detalles, String medioPago);

    Boleta obtenerBoleta(Long id);

    List<Boleta> listarBoletasCliente(Long idCliente);

    List<DetalleBoleta> listarDetallesBoleta(Long idBoleta);

    List<Boleta> listarTodas();

}
