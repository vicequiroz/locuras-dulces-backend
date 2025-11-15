package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface DetalleBoletaRepository extends CrudRepository<DetalleBoleta, Long> {
    List<DetalleBoleta> findByBoletaId(Long boletaId); // para ver detalles de una boleta
}
