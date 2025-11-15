package com.vicequiroz.backend_locurasdulces.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Boleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_boleta;

    private LocalDate fecha;

    private Long total;         // Total con IVA incluido
    private Long totalAfecto;   // Total sin IVA
    private Long iva;           // IVA calculado (19%)

    private String medioPago;   // "Débito", "Crédito", "Efectivo"

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Usuario cliente;

    @OneToMany(mappedBy = "boleta", cascade = CascadeType.ALL)
    private List<DetalleBoleta> detalles;
}