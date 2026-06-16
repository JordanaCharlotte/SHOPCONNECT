package com.ShopConnect.Usuarios.repository;

import com.ShopConnect.Usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Usuario> listarTodos() { return findAll(); }
    default Optional<Usuario> buscarPorId(Long id) { return findById(id); }
    default Usuario guardar(Usuario usuario) { return save(usuario); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    Usuario findByEmail(String email);
    boolean existsByEmail(String email);
    List<Usuario> findByRolId(Long rolId);
    List<Usuario> findByActivo(Boolean activo);
}