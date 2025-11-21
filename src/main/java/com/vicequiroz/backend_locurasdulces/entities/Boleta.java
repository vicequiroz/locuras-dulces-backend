package com.vicequiroz.backend_locurasdulces.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Boleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBoleta;

    private LocalDate fecha;

    private Long total;         // Total con IVA incluido
    private Long totalAfecto;   // Total sin IVA
    private Long iva;           // IVA calculado (19%)

    private String medioPago;   // "Débito", "Crédito", "Efectivo"

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @JsonIgnore
    private Usuario cliente;

    @OneToMany(mappedBy = "boleta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleBoleta> detalles = new ArrayList<>();

}