package com.ShopConnect.Usuarios.Service;

import com.ShopConnect.Usuarios.Model.*;
import com.ShopConnect.Usuarios.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

        // email único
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
}