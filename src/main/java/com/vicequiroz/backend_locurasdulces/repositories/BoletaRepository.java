package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface BoletaRepository extends CrudRepository<Boleta, Long> {
    List<Boleta> findByClienteId(Long clienteId); // para historial del cliente
}
