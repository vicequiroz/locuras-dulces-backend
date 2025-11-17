package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServicesImpl implements UsuarioServices {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public Usuario crear(Usuario usuario) {
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario obtenerId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public List<Usuario> listarTodos() {
        return (List<Usuario>) usuarioRepository.findAll();
    }

    @Override
    public Usuario actualizar(Long id, Usuario actualizado) {
        Usuario existente = obtenerId(id);
        existente.setNombre(actualizado.getNombre());
        existente.setCorreo(actualizado.getCorreo());
        existente.setTelefono(actualizado.getTelefono());
        existente.setDireccion(actualizado.getDireccion());
        existente.setRegion(actualizado.getRegion());
        existente.setComuna(actualizado.getComuna());
        existente.setRol(actualizado.getRol());
        existente.setActivo(actualizado.getActivo());
        return usuarioRepository.save(existente);
    }

    @Override
    public Usuario desactivar(Long id) {
        Usuario usuario = obtenerId(id);
        usuario.setActivo(false);
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario activar(Long id) {
        Usuario usuario = obtenerId(id);
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public boolean existeCorreo(String correo) {
        return usuarioRepository.existsByCorreo(correo);
    }

    @Override
    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo);
    }

    @Override
    public long contarUsuarios() {
        return usuarioRepository.count();
    }
}
