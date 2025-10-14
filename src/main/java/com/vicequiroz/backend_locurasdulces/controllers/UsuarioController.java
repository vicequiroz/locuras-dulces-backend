package com.vicequiroz.backend_locurasdulces.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.repositories.UsuarioRepository;

import java.util.List;
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:5173")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

@PostMapping("/registrar")
public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
    if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
        return ResponseEntity.badRequest().body("Correo ya registrado");
    }
    Usuario savedUser = usuarioRepository.save(usuario);
    return ResponseEntity.ok(savedUser);
}

}
