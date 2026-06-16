package com.ShopConnect.Pedidos.repository;

import com.ShopConnect.Pedidos.model.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<DetallePedido> listarTodos() { return findAll(); }
    default Optional<DetallePedido> buscarPorId(Long id) { return findById(id); }
    default DetallePedido guardar(DetallePedido detalle) { return save(detalle); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}