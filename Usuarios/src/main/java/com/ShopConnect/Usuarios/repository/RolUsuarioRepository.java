package com.ShopConnect.Usuarios.repository;

import com.ShopConnect.Usuarios.model.RolUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RolUsuarioRepository extends JpaRepository<RolUsuario, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<RolUsuario> listarTodos() { return findAll(); }
    default Optional<RolUsuario> buscarPorId(Long id) { return findById(id); }
    default RolUsuario guardar(RolUsuario rol) { return save(rol); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}