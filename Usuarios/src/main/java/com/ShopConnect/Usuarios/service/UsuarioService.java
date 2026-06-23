package com.ShopConnect.Usuarios.service;

import com.ShopConnect.Usuarios.dto.UsuarioLoginEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioPerfilSalidaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioRegistroEntradaDTO;
import com.ShopConnect.Usuarios.model.Usuario;
import com.ShopConnect.Usuarios.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

// Marca la clase como componente de negocio para que Spring pueda inyectarla.
@Service
public class UsuarioService {

    // Logger para registrar eventos del servicio.
    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    // Repositorio JPA usado para acceder a la tabla USUARIOS.
    private final UsuarioRepository usuarioRepository;

    // Inyeccion por constructor del repositorio.
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Registra un nuevo usuario en el sistema.
    @Transactional
    public Usuario registrar(UsuarioRegistroEntradaDTO dto) {
        log.info("[UsuarioService] Registrando usuario: {}", dto.getEmail());
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());
        return usuarioRepository.save(usuario);
    }

    // Autentica un usuario por email y password.
    public Usuario autenticar(String email, String password) {
        log.info("[UsuarioService] Autenticando usuario: {}", email);
        Usuario usuario = usuarioRepository.findByEmail(email);
        if (usuario != null && usuario.getPassword().equals(password)) {
            return usuario;
        }
        return null;
    }

    // Lista todos los usuarios, con filtros opcionales por rol y activo.
    public List<Usuario> listar(Long rolId, Boolean activo) {
        log.info("[UsuarioService] Listando usuarios");
        if (rolId != null) return usuarioRepository.findByRolId(rolId);
        if (activo != null) return usuarioRepository.findByActivo(activo);
        return usuarioRepository.findAll();
    }

    // Busca un usuario por su identificador y lo convierte a DTO.
    public UsuarioPerfilSalidaDTO buscarPorIdDTO(Long id) {
        log.info("[UsuarioService] Buscando usuario por ID: {}", id);
        return usuarioRepository.findById(id)
                .map(this::convertirAPerfilDTO)
                .orElse(null);
    }

    // Actualiza los datos de un usuario existente.
    @Transactional
    public Usuario actualizar(Long id, UsuarioRegistroEntradaDTO dto) {
        log.info("[UsuarioService] Actualizando usuario ID: {}", id);
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario == null) return null;
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());
        return usuarioRepository.save(usuario);
    }

    // Elimina un usuario por su identificador.
    @Transactional
    public void eliminar(Long id) {
        log.info("[UsuarioService] Eliminando usuario ID: {}", id);
        usuarioRepository.deleteById(id);
    }

    // Convierte una entidad Usuario en DTO de perfil.
    private UsuarioPerfilSalidaDTO convertirAPerfilDTO(Usuario usuario) {
        UsuarioPerfilSalidaDTO dto = new UsuarioPerfilSalidaDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        return dto;
    }
}