package com.vicequiroz.backend_locurasdulces.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String telefono;
    private String motivo;
    private String asunto;

    @Column(length = 1000)
    private String mensaje;

    private LocalDateTime fecha = LocalDateTime.now();
}
