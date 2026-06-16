package com.ShopConnect.Pagos.repository;

import com.ShopConnect.Pagos.model.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<MetodoPago> listarTodos() { return findAll(); }
    default Optional<MetodoPago> buscarPorId(Long id) { return findById(id); }
    default MetodoPago guardar(MetodoPago metodo) { return save(metodo); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}