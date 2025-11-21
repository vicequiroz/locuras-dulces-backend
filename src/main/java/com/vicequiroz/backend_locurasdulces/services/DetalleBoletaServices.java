package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import java.util.List;

public interface DetalleBoletaServices {

    DetalleBoleta obtenerId(Long id);

    List<DetalleBoleta> listarTodos();

    List<DetalleBoleta> listarPorBoleta(Long idBoleta);

    void eliminar(Long id);
}
