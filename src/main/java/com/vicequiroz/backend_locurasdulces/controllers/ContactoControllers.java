package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Contacto;
import com.vicequiroz.backend_locurasdulces.services.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(
    name = "Contacto",
    description = "Endpoints del formulario de contacto 💌.<br>" +
                  "Permite registrar y listar mensajes enviados desde la página web.")

@RestController
@RequestMapping("/api/contacto")
@CrossOrigin(origins = "*")
public class ContactoControllers {

    @Autowired
    private ContactoService contactoService;

    @Operation(
        summary = "📩 Enviar mensaje de contacto",
        description = """
            Guarda un mensaje enviado desde el formulario de contacto del sitio web.<br>
            Este endpoint es utilizado por el frontend para registrar consultas de clientes."""
    )
    @PostMapping
    public ResponseEntity<Contacto> crearContacto(@RequestBody Contacto contacto) {
        Contacto guardado = contactoService.guardarContacto(contacto);
        return ResponseEntity.ok(guardado);
    }

     @Operation(
        summary = "📋 Listar mensajes de contacto",
        description = """
            Devuelve una lista con todos los mensajes enviados por los usuarios desde el formulario de contacto.<br>
            <b>Uso recomendado:</b> panel de administración o revisión de solicitudes de clientes.""")
    @GetMapping
    public ResponseEntity<List<Contacto>> obtenerContactos() {
        List<Contacto> contactos = contactoService.obtenerTodos();
        return ResponseEntity.ok(contactos);
    }
}
