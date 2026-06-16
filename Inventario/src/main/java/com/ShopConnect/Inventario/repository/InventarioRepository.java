package com.ShopConnect.Inventario.repository;

import com.ShopConnect.Inventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Inventario> listarTodos() { return findAll(); }
    default Optional<Inventario> buscarPorId(Long id) { return findById(id); }
    default Inventario guardar(Inventario inventario) { return save(inventario); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    Optional<Inventario> findByProductoId(Long productoId);
}