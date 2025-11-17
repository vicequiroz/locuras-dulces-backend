package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Producto;
import java.util.List;

public interface ProductoServices {

    Producto crear(Producto producto);
    Producto obtenerId(Long id);
    List<Producto> listarTodas();
    void eliminar(Long id);
    Producto actualizar(Long id, Producto productoActualizado);
    List<Producto> listarDestacados();
    Producto desactivar(Long id);
    Producto activar(Long id);
    long contarProductos();
    List<Producto> listarStockBajo();

}
