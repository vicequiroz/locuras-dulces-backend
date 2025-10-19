package com.vicequiroz.backend_locurasdulces.controllers;

import com.vicequiroz.backend_locurasdulces.entities.Contacto;
import com.vicequiroz.backend_locurasdulces.services.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacto")
@CrossOrigin(origins = "*")
public class ContactoControllers {

    @Autowired
    private ContactoService contactoService;

    @PostMapping
    public ResponseEntity<Contacto> crearContacto(@RequestBody Contacto contacto) {
        Contacto guardado = contactoService.guardarContacto(contacto);
        return ResponseEntity.ok(guardado);
    }

    @GetMapping
    public ResponseEntity<List<Contacto>> obtenerContactos() {
        List<Contacto> contactos = contactoService.obtenerTodos();
        return ResponseEntity.ok(contactos);
    }
}
