package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Contacto;
import com.vicequiroz.backend_locurasdulces.repositories.ContactoRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepositories contactoRepositories;

    public Contacto guardarContacto(Contacto contacto) {
       
        return contactoRepositories.save(contacto);
    }

    public List<Contacto> obtenerTodos() {
        return contactoRepositories.findAll();
    }
}
