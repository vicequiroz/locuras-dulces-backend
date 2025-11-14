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
                  "Permite crear, listar, actualizar, desactivar y autenticar usuarios.")

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioServices usuarioServices;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Crear usuario
     @Operation(summary = "Registrar nuevo usuario", description = "Crea un nuevo usuario en el sistema")
    @PostMapping
    public ResponseEntity<?> crearUsuario(@Valid @RequestBody Usuario usuario) {
        if (usuarioServices.existeCorreo(usuario.getCorreo())) {
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }
        Usuario nuevo = usuarioServices.crear(usuario);
        return ResponseEntity.ok(nuevo);
    }

    //  Listar todos
    @Operation(
        summary = "Listar todos los usuarios",
        description = "Obtiene la lista completa de usuarios registrados, incluyendo su estado (activo o inactivo).")
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioServices.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

    //  Contar total usuarios
    @Operation(
    summary = "Contar usuarios registrados",
    description = "Devuelve el número total de usuarios registrados en el sistema."
)
    @GetMapping("/total")
    public ResponseEntity<Long> contarUsuarios() {
        long total = usuarioServices.contarUsuarios();
        return ResponseEntity.ok(total);
    }

    //  Obtener por ID
     @Operation(
        summary = "Obtener usuario por ID",
        description = "Busca un usuario específico mediante su ID y devuelve sus datos completos.")
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        Usuario usuario = usuarioServices.obtenerId(id);
        return ResponseEntity.ok(usuario);
    }

    //  Actualizar
    @Operation(
        summary = "Actualizar usuario",
        description = """
            Permite modificar los datos personales o el rol de un usuario existente.<br>
            Si el usuario no existe, devuelve un error 404.
            """)
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody Usuario actualizado) {
        Usuario usuario = usuarioServices.actualizar(id, actualizado);
        return ResponseEntity.ok(usuario);
    }

    //  Desactivar
    @Operation(
        summary = "Desactivar usuario",
        description = "Cambia el estado del usuario a inactivo sin eliminarlo de la base de datos.")
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Usuario> desactivarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioServices.desactivar(id);
        return ResponseEntity.ok(usuario);
    }

    // Buscar por correo
     @Operation(
        summary = "Buscar usuario por correo",
        description = "Obtiene los datos de un usuario usando su dirección de correo electrónico.")

    @GetMapping("/correo/{correo}")
    public ResponseEntity<Usuario> buscarPorCorreo(@PathVariable String correo) {
        Usuario usuario = usuarioServices.buscarPorCorreo(correo);
        return ResponseEntity.ok(usuario);
    }

    // Verificar si correo existe

    @Operation(
        summary = "Verificar existencia de correo",
        description = "Verifica si el correo ingresado ya está registrado en el sistema. Devuelve true o false.")
    @GetMapping("/existe/{correo}")
    public ResponseEntity<Boolean> existeCorreo(@PathVariable String correo) {
        boolean existe = usuarioServices.existeCorreo(correo);
        return ResponseEntity.ok(existe);
    }

    //  Login con encriptación
     @Operation(
        summary = "Iniciar sesión de usuario",
        description = """
            Valida las credenciales del usuario (correo y contraseña).<br>
            - Si son correctas, devuelve los datos del usuario.<br>
            - Si el usuario está desactivado o las credenciales son inválidas, devuelve error 401.""")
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