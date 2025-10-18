package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    boolean existsByCorreo(String correo);
    Usuario findByCorreo(String correo);
}