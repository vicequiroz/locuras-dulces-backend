package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import java.util.List;

public interface UsuarioServices {

    Usuario crear(Usuario usuario);
    Usuario obtenerId(Long id);
    List<Usuario> listarTodos();
    Usuario actualizar(Long id, Usuario usuarioActualizado);
    Usuario desactivar(Long id);
    Usuario activar(Long id); 
    void eliminar(Long id);   
    boolean existeCorreo(String correo);
    Usuario buscarPorCorreo(String correo);
    long contarUsuarios();
}
