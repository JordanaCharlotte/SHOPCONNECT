package com.ShopConnect.Usuarios.repository;

import com.ShopConnect.Usuarios.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Direccion> listarTodos() { return findAll(); }
    default Optional<Direccion> buscarPorId(Long id) { return findById(id); }
    default Direccion guardar(Direccion direccion) { return save(direccion); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}