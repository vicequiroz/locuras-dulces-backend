package com.vicequiroz.backend_locurasdulces.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class DetalleBoleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalle;

    @ManyToOne
    @JoinColumn(name = "boleta_id")
    @JsonIgnore // evita bucle JSON boleta → detalles → boleta
    private Boleta boleta;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    private Integer cantidad;

    private Long precioUnitario; // con IVA
    private Long subtotal;       // precioUnitario * cantidad

    public void setPrecioUnitario(Long precioUnitario) {
    this.precioUnitario = precioUnitario;
}

}
