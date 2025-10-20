package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.services.UsuarioServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioServices usuarioServices;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // ✅ Crear usuario
    @PostMapping
    public ResponseEntity<?> crearUsuario(@Valid @RequestBody Usuario usuario) {
        if (usuarioServices.existeCorreo(usuario.getCorreo())) {
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }
        Usuario nuevo = usuarioServices.crear(usuario);
        return ResponseEntity.ok(nuevo);
    }

    // ✅ Listar todos
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioServices.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

    // ✅ Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        Usuario usuario = usuarioServices.obtenerId(id);
        return ResponseEntity.ok(usuario);
    }

    // ✅ Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody Usuario actualizado) {
        Usuario usuario = usuarioServices.actualizar(id, actualizado);
        return ResponseEntity.ok(usuario);
    }

    // ✅ Desactivar
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Usuario> desactivarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioServices.desactivar(id);
        return ResponseEntity.ok(usuario);
    }

    // ✅ Buscar por correo
    @GetMapping("/correo/{correo}")
    public ResponseEntity<Usuario> buscarPorCorreo(@PathVariable String correo) {
        Usuario usuario = usuarioServices.buscarPorCorreo(correo);
        return ResponseEntity.ok(usuario);
    }

    // ✅ Verificar si correo existe
    @GetMapping("/existe/{correo}")
    public ResponseEntity<Boolean> existeCorreo(@PathVariable String correo) {
        boolean existe = usuarioServices.existeCorreo(correo);
        return ResponseEntity.ok(existe);
    }

    // ✅ Login con encriptación
    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Usuario loginData) {
    // Buscar usuario por correo
    Usuario usuario = usuarioServices.buscarPorCorreo(loginData.getCorreo());

    // Verificar si existe y está activo
    if (usuario == null || Boolean.FALSE.equals(usuario.getActivo())) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body("Usuario no encontrado o desactivado");
    }

    // Verificar contraseña
    if (!passwordEncoder.matches(loginData.getContrasena(), usuario.getContrasena())) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body("Correo o contraseña incorrectos");
    }

    // Retornar usuario
    return ResponseEntity.ok(usuario);
}
   
}