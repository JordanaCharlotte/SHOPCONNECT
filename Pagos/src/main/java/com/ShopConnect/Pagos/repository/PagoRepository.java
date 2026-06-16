package com.ShopConnect.Pagos.repository;

import com.ShopConnect.Pagos.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Pago> listarTodos() { return findAll(); }
    default Optional<Pago> buscarPorId(Long id) { return findById(id); }
    default Pago guardar(Pago pago) { return save(pago); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    List<Pago> findByPedidoId(Long pedidoId);
}