package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetalleBoletaRepository extends CrudRepository<DetalleBoleta, Long> {
    List<DetalleBoleta> findByBoletaId(Long boletaId); // para ver detalles de una boleta
}