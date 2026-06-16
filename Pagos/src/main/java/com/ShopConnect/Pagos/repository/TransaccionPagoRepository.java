package com.ShopConnect.Pagos.repository;

import com.ShopConnect.Pagos.model.TransaccionPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransaccionPagoRepository extends JpaRepository<TransaccionPago, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<TransaccionPago> listarTodos() { return findAll(); }
    default Optional<TransaccionPago> buscarPorId(Long id) { return findById(id); }
    default TransaccionPago guardar(TransaccionPago transaccion) { return save(transaccion); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    List<TransaccionPago> findByPagoId(Long pagoId);
}