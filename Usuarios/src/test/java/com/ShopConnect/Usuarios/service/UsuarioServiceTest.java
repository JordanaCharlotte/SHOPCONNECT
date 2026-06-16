package com.ShopConnect.Usuarios.service;

import com.ShopConnect.Usuarios.model.Direccion;
import com.ShopConnect.Usuarios.model.RolUsuario;
import com.ShopConnect.Usuarios.model.Usuario;
import com.ShopConnect.Usuarios.repository.DireccionRepository;
import com.ShopConnect.Usuarios.repository.RolUsuarioRepository;
import com.ShopConnect.Usuarios.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RolUsuarioRepository rolUsuarioRepository;

    @Mock
    private DireccionRepository direccionRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;
    private RolUsuario rol;
    private Direccion direccion;

    @BeforeEach
    void setUp() {
        rol = new RolUsuario();
        rol.setId(1L);
        rol.setNombre("CLIENTE");

        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan Pérez");
        usuario.setEmail("juan@test.com");
        usuario.setPassword("123456");
        usuario.setActivo(true);
        usuario.setRol(rol);

        direccion = new Direccion();
        direccion.setId(1L);
        direccion.setCalle("Calle Falsa 123");
        direccion.setCiudad("Santiago");
        direccion.setRegion("RM");
        direccion.setUsuario(usuario);
    }

    // ===== TEST: CREAR USUARIO =====
    @Test
    void crear_CuandoEmailUnico_DeberiaCrearUsuario() {
        when(usuarioRepository.existsByEmail("juan@test.com")).thenReturn(false);
        when(rolUsuarioRepository.findById(1L)).thenReturn(Optional.of(rol));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.crear(usuario, 1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("juan@test.com", resultado.getEmail());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void crear_CuandoEmailDuplicado_DeberiaRetornarNull() {
        when(usuarioRepository.existsByEmail("juan@test.com")).thenReturn(true);

        Usuario resultado = usuarioService.crear(usuario, 1L);

        assertNull(resultado);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void crear_CuandoRolNoExiste_DeberiaRetornarNull() {
        when(usuarioRepository.existsByEmail("juan@test.com")).thenReturn(false);
        when(rolUsuarioRepository.findById(1L)).thenReturn(Optional.empty());

        Usuario resultado = usuarioService.crear(usuario, 1L);

        assertNull(resultado);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    // ===== TEST: BUSCAR USUARIO =====
    @Test
    void buscarPorId_CuandoExiste_DeberiaRetornarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void buscarPorId_CuandoNoExiste_DeberiaRetornarNull() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Usuario resultado = usuarioService.buscarPorId(99L);

        assertNull(resultado);
    }

    @Test
    void buscarPorEmail_CuandoExiste_DeberiaRetornarUsuario() {
        when(usuarioRepository.findByEmail("juan@test.com")).thenReturn(usuario);

        Usuario resultado = usuarioService.buscarPorEmail("juan@test.com");

        assertNotNull(resultado);
        assertEquals("juan@test.com", resultado.getEmail());
    }

    // ===== TEST: LISTAR USUARIOS =====
    @Test
    void listar_SinFiltros_DeberiaRetornarTodos() {
        List<Usuario> usuarios = Arrays.asList(usuario);
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.listar(null, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void listar_FiltroPorRol_DeberiaRetornarUsuariosDelRol() {
        List<Usuario> usuarios = Arrays.asList(usuario);
        when(usuarioRepository.findByRolId(1L)).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.listar(1L, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findByRolId(1L);
    }

    @Test
    void listar_FiltroPorActivo_DeberiaRetornarUsuariosActivos() {
        List<Usuario> usuarios = Arrays.asList(usuario);
        when(usuarioRepository.findByActivo(true)).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.listar(null, true);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findByActivo(true);
    }

    // ===== TEST: AGREGAR DIRECCIÓN =====
    @Test
    void agregarDireccion_CuandoUsuarioExiste_DeberiaAgregarDireccion() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(direccionRepository.save(any(Direccion.class))).thenReturn(direccion);

        Direccion resultado = usuarioService.agregarDireccion(1L, direccion);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Calle Falsa 123", resultado.getCalle());
        verify(direccionRepository, times(1)).save(any(Direccion.class));
    }

    @Test
    void agregarDireccion_CuandoUsuarioNoExiste_DeberiaRetornarNull() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Direccion resultado = usuarioService.agregarDireccion(99L, direccion);

        assertNull(resultado);
        verify(direccionRepository, never()).save(any(Direccion.class));
    }
}