package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.DetalleBoleta;
import com.vicequiroz.backend_locurasdulces.repositories.DetalleBoletaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleBoletaServicesImpl implements DetalleBoletaServices {

    @Autowired
    private DetalleBoletaRepository detalleBoletaRepository;

    @Override
    public DetalleBoleta obtenerId(Long id) {
        return detalleBoletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle de boleta no encontrado"));
    }

    @Override
    public List<DetalleBoleta> listarTodos() {
        return (List<DetalleBoleta>) detalleBoletaRepository.findAll();
    }

    @Override
    public List<DetalleBoleta> listarPorBoleta(Long idBoleta) {
        return detalleBoletaRepository.findByBoletaId(idBoleta);
    }

    @Override
    public void eliminar(Long id) {
        if (!detalleBoletaRepository.existsById(id)) {
            throw new RuntimeException("Detalle de boleta no encontrado");
        }
        detalleBoletaRepository.deleteById(id);
    }
}
