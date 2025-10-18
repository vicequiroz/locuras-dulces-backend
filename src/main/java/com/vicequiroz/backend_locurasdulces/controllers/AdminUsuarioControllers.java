package com.vicequiroz.backend_locurasdulces.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.repositories.UsuarioRepository;
import java.util.List;

@RestController
@RequestMapping("/api/admin/usuarios")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminUsuarioControllers {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario) {
    // Verificar si el correo ya existe
    if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
        return ResponseEntity.badRequest().body(null); // correo ya registrado
    }

    // Asignar rol por defecto si no viene
    if (usuario.getRol() == null) {
        usuario.setRol("USER");
    }

    // Fecha de registro automática
    usuario.setFechaRegistro(java.time.LocalDateTime.now());

    Usuario savedUser = usuarioRepository.save(usuario);
    return ResponseEntity.ok(savedUser);
}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
