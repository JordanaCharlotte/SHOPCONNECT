package com.ShopConnect.Usuarios.service;

import com.ShopConnect.Usuarios.model.*;
import com.ShopConnect.Usuarios.repository.*;
import com.ShopConnect.Usuarios.dto.UsuarioLoginEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioRegistroEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioPerfilSalidaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolUsuarioRepository rolUsuarioRepository;

    @Autowired
    private DireccionRepository direccionRepository;

    
    public List<Usuario> listar(Long rolId, Boolean activo) {

        if (rolId != null) {
            return usuarioRepository.findByRolId(rolId);
        }

        if (activo != null) {
            return usuarioRepository.findByActivo(activo);
        }

        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Usuario crear(Usuario usuario, Long rolId) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return null;
        }

        RolUsuario rol = rolUsuarioRepository.findById(rolId).orElse(null);

        if (rol == null) {
            return null;
        }

        usuario.setRol(rol);
        usuario.setActivo(true);

        return usuarioRepository.save(usuario);
    }

    public Direccion agregarDireccion(Long usuarioId, Direccion direccion) {

        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);

        if (usuario == null) {
            return null;
        }

        direccion.setUsuario(usuario);
        return direccionRepository.save(direccion);
    }

    // ========== MÃ‰TODOS CON DTO ==========

    public UsuarioPerfilSalidaDTO registrar(UsuarioRegistroEntradaDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya estÃ¡ registrado");
        }

        RolUsuario rol = rolUsuarioRepository.findById(2L)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());
        usuario.setRol(rol);
        usuario.setActivo(true);

        Usuario saved = usuarioRepository.save(usuario);

        UsuarioPerfilSalidaDTO response = new UsuarioPerfilSalidaDTO();
        response.setId(saved.getId());
        response.setNombre(saved.getNombre());
        response.setEmail(saved.getEmail());
        response.setRol(saved.getRol().getNombre());
        response.setFechaRegistro(LocalDateTime.now());

        return response;
    }

    public UsuarioPerfilSalidaDTO login(UsuarioLoginEntradaDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail());
        
        if (usuario == null || !usuario.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Email o contraseÃ±a incorrectos");
        }

        if (!usuario.getActivo()) {
            throw new RuntimeException("Usuario inactivo");
        }

        UsuarioPerfilSalidaDTO response = new UsuarioPerfilSalidaDTO();
        response.setId(usuario.getId());
        response.setNombre(usuario.getNombre());
        response.setEmail(usuario.getEmail());
        response.setRol(usuario.getRol().getNombre());
        response.setFechaRegistro(LocalDateTime.now());

        return response;
    }
}