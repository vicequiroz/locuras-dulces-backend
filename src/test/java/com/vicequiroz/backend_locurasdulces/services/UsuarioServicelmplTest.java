package com.vicequiroz.backend_locurasdulces.services;

import com.vicequiroz.backend_locurasdulces.entities.Usuario;
import com.vicequiroz.backend_locurasdulces.repositories.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServicesImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioServicesImpl usuarioServices;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Crear usuario con contraseña encriptada
    @Test
    void testCrearUsuario() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Paula Rojas");
        usuario.setCorreo("paula@example.com");
        usuario.setContrasena("123456");

        // Simula que la contraseña se encripta
        when(passwordEncoder.encode("123456")).thenReturn("encoded123");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario resultado = usuarioServices.crear(usuario);

        // Verificaciones
        assertNotNull(resultado);
        assertEquals("Paula Rojas", resultado.getNombre());
        assertEquals("encoded123", resultado.getContrasena());
        assertTrue(resultado.getActivo());
        verify(usuarioRepository, times(1)).save(usuario);
    }

    //  Test 2: Listar todos los usuarios
    @Test
    void testListarTodosLosUsuarios() {
        Usuario u1 = new Usuario();
        u1.setId(1L);
        Usuario u2 = new Usuario();
        u2.setId(2L);

        when(usuarioRepository.findAll()).thenReturn(List.of(u1, u2));

        List<Usuario> lista = usuarioServices.listarTodos();

        assertEquals(2, lista.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    // Test 3: Buscar por correo
    @Test
    void testBuscarPorCorreo() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setCorreo("paula@example.com");

        when(usuarioRepository.findByCorreo("paula@example.com")).thenReturn(usuario);

        Usuario resultado = usuarioServices.buscarPorCorreo("paula@example.com");

        assertNotNull(resultado);
        assertEquals("paula@example.com", resultado.getCorreo());
        verify(usuarioRepository, times(1)).findByCorreo("paula@example.com");
    }
}
