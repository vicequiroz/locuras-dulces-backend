package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.services.UsuarioServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
    name = "Usuarios",
    description = "Endpoints para la gestión de usuarios del sistema Locuras Dulces. " +
                  "Permite crear, listar, actualizar, desactivar, activar, eliminar y autenticar usuarios."
)
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioServices usuarioServices;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Operation(summary = "Registrar nuevo usuario", description = "Crea un nuevo usuario en el sistema")
    @PostMapping
    public ResponseEntity<?> crearUsuario(@Valid @RequestBody Usuario usuario) {
        if (usuarioServices.existeCorreo(usuario.getCorreo())) {
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }
        Usuario nuevo = usuarioServices.crear(usuario);
        return ResponseEntity.ok(nuevo);
    }

    @Operation(summary = "Listar todos los usuarios", description = "Obtiene la lista completa de usuarios registrados.")
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return ResponseEntity.ok(usuarioServices.listarTodos());
    }

    @Operation(summary = "Contar usuarios registrados", description = "Devuelve el número total de usuarios registrados.")
    @GetMapping("/total")
    public ResponseEntity<Long> contarUsuarios() {
        return ResponseEntity.ok(usuarioServices.contarUsuarios());
    }

    @Operation(summary = "Obtener usuario por ID", description = "Busca un usuario específico mediante su ID.")
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.obtenerId(id));
    }

    @Operation(summary = "Actualizar usuario", description = "Modifica los datos personales o el rol de un usuario existente.")
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody Usuario actualizado) {
        return ResponseEntity.ok(usuarioServices.actualizar(id, actualizado));
    }

    @Operation(summary = "Desactivar usuario", description = "Cambia el estado del usuario a inactivo sin eliminarlo.")
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Usuario> desactivarUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.desactivar(id));
    }

    @Operation(summary = "Activar usuario", description = "Reactiva un usuario previamente desactivado.")
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Usuario> activarUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.activar(id));
    }

    @Operation(summary = "Eliminar usuario", description = "Elimina definitivamente al usuario de la base de datos.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        usuarioServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar usuario por correo", description = "Obtiene los datos de un usuario usando su correo.")
    @GetMapping("/correo/{correo}")
    public ResponseEntity<Usuario> buscarPorCorreo(@PathVariable String correo) {
        return ResponseEntity.ok(usuarioServices.buscarPorCorreo(correo));
    }

    @Operation(summary = "Verificar existencia de correo", description = "Devuelve true si el correo ya está registrado.")
    @GetMapping("/existe/{correo}")
    public ResponseEntity<Boolean> existeCorreo(@PathVariable String correo) {
        return ResponseEntity.ok(usuarioServices.existeCorreo(correo));
    }

    @Operation(summary = "Iniciar sesión de usuario", description = "Valida las credenciales del usuario.")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario loginData) {
        Usuario usuario = usuarioServices.buscarPorCorreo(loginData.getCorreo());

        if (usuario == null || Boolean.FALSE.equals(usuario.getActivo())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Usuario no encontrado o desactivado");
        }

        if (!passwordEncoder.matches(loginData.getContrasena(), usuario.getContrasena())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Correo o contraseña incorrectos");
        }

        return ResponseEntity.ok(usuario);
    }
}