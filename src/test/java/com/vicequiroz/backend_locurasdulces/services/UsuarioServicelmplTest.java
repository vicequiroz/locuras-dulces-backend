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
        usuario.setNombre("Paula");
        usuario.setApellido("Rojas");
        usuario.setEmail("paula@example.com");
        usuario.setContrasena("123456");

        when(passwordEncoder.encode("123456")).thenReturn("encoded123");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario resultado = usuarioServices.crear(usuario);

        assertNotNull(resultado);
        assertEquals("Paula", resultado.getNombre());
        assertEquals("Rojas", resultado.getApellido());
        assertEquals("encoded123", resultado.getContrasena());
        assertTrue(resultado.getActivo());
        verify(usuarioRepository, times(1)).save(usuario);
    }

    // Test 2: Listar todos los usuarios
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

    // Test 3: Buscar por email
    @Test
    void testBuscarPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("paula@example.com");

        when(usuarioRepository.findByEmail("paula@example.com")).thenReturn(usuario);

        Usuario resultado = usuarioServices.buscarPorEmail("paula@example.com");

        assertNotNull(resultado);
        assertEquals("paula@example.com", resultado.getEmail());
        verify(usuarioRepository, times(1)).findByEmail("paula@example.com");
    }
}