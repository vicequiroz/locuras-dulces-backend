package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.dto.DetalleBoletaDTO;
import com.vicequiroz.backend_locurasdulces.entities.Boleta;
import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import com.vicequiroz.backend_locurasdulces.entities.Producto;
import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.repositories.BoletaRepository;
import com.vicequiroz.backend_locurasdulces.repositories.DetalleBoletaRepository;
import com.vicequiroz.backend_locurasdulces.repositories.ProductoRepositories;
import com.vicequiroz.backend_locurasdulces.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BoletaServicesImpl implements BoletaServices {

    @Autowired
    private BoletaRepository boletaRepository;

    @Autowired
    private DetalleBoletaRepository detalleBoletaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepositories productoRepositories;

    @Override
    public Boleta generarBoleta(Long idUsuario, List<DetalleBoletaDTO> detallesDTO, String medioPago) {
        Usuario cliente = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        long total = 0;
        List<DetalleBoleta> detalles = new ArrayList<>();

        for (DetalleBoletaDTO dto : detallesDTO) {
            Producto producto = productoRepositories.findById(dto.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setProducto(producto);
            detalle.setCantidad(dto.getCantidad());
            detalle.setPrecio_unitario(producto.getPrecio());
            detalle.setSubtotal(producto.getPrecio() * dto.getCantidad());

            total += detalle.getSubtotal();
            detalles.add(detalle);
        }

        long totalAfecto = Math.round(total / 1.19);
        long iva = total - totalAfecto;

        Boleta boleta = new Boleta();
        boleta.setFecha(LocalDate.now());
        boleta.setCliente(cliente);
        boleta.setTotal(total);
        boleta.setTotalAfecto(totalAfecto);
        boleta.setIva(iva);
        boleta.setMedioPago(medioPago);

        Boleta boletaGuardada = boletaRepository.save(boleta);

        for (DetalleBoleta detalle : detalles) {
            detalle.setBoleta(boletaGuardada);
            detalleBoletaRepository.save(detalle);
        }

        return boletaGuardada;
    }

    @Override
    public Boleta obtenerBoleta(Long id) {
        return boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta no encontrada"));
    }

    @Override
    public List<Boleta> listarBoletasCliente(Long idCliente) {
        return boletaRepository.findByClienteId(idCliente);
    }

    @Override
    public List<DetalleBoleta> listarDetallesBoleta(Long idBoleta) {
        return detalleBoletaRepository.findByBoletaId(idBoleta);
    }
}