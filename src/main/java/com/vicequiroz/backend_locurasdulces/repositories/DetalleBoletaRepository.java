package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetalleBoletaRepository extends CrudRepository<DetalleBoleta, Long> {

    // Forma segura usando @Query para evitar problemas con guion bajo
    @Query("SELECT d FROM DetalleBoleta d WHERE d.boleta.id_boleta = :idBoleta")
    List<DetalleBoleta> findByBoletaId(@Param("idBoleta") Long idBoleta);

}
