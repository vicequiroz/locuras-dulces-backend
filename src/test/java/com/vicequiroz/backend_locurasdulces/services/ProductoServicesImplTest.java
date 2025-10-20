package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Producto;
import com.vicequiroz.backend_locurasdulces.repositories.ProductoRepositories;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServicesImplTest {

    @Mock
    private ProductoRepositories productoRepositories;

    @InjectMocks
    private ProductoServicesImpl productoServices;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Crear producto
    @Test
    void testCrearProducto() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Brownie");
        producto.setPrecio(2500L); 
        producto.setStock(10);
        producto.setActivo(true);

        when(productoRepositories.save(any(Producto.class))).thenReturn(producto);

        Producto resultado = productoServices.crear(producto);

        assertNotNull(resultado);
        assertEquals("Brownie", resultado.getNombre());
        assertEquals(2500L, resultado.getPrecio());
        verify(productoRepositories, times(1)).save(producto);
    }

    // Test 2: Listar todos los productos
    @Test
    void testListarTodosLosProductos() {
        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombre("Galletas");
        Producto p2 = new Producto();
        p2.setId(2L);
        p2.setNombre("Chocman");

        when(productoRepositories.findAll()).thenReturn(List.of(p1, p2));

        List<Producto> lista = productoServices.listarTodas();

        assertEquals(2, lista.size());
        verify(productoRepositories, times(1)).findAll();
    }

    // Test 3: Buscar producto por ID existente
    @Test
    void testObtenerProductoPorIdExistente() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Super 8");

        when(productoRepositories.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoServices.obtenerId(1L);

        assertNotNull(resultado);
        assertEquals("Super 8", resultado.getNombre());
        verify(productoRepositories, times(1)).findById(1L);
    }

    // Test 4: Eliminar producto existente
    @Test
    void testEliminarProductoExistente() {
        when(productoRepositories.existsById(1L)).thenReturn(true);
        doNothing().when(productoRepositories).deleteById(1L);

        productoServices.eliminar(1L);

        verify(productoRepositories, times(1)).deleteById(1L);
    }
}
