package com.vicequiroz.backend_locurasdulces.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private Long precio;
    private String foto;
    private Boolean destacado;
    private Boolean activo = true;
    private Integer stock;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @JsonIgnoreProperties("productos") // permite enviar la categoría al frontend
    private Categoria categoria;
}
