package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.Producto;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface ProductoRepositories extends CrudRepository<Producto, Long> {
    List<Producto> findByDestacadoTrue();
    List<Producto> findByStockLessThan(int cantidad);
}
