package com.ShopConnect.Inventario.repository;

import com.ShopConnect.Inventario.model.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<MovimientoInventario> listarTodos() { return findAll(); }
    default Optional<MovimientoInventario> buscarPorId(Long id) { return findById(id); }
    default MovimientoInventario guardar(MovimientoInventario movimiento) { return save(movimiento); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}