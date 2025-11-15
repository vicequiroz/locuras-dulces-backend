package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.Producto;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepositories extends CrudRepository<Producto, Long> {
    List<Producto> findByDestacadoTrue();
    List<Producto> findByStockLessThan(int cantidad);
}
