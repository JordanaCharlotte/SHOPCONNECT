package com.ShopConnect.Pedidos.repository;

import com.ShopConnect.Pedidos.model.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstadoPedidoRepository extends JpaRepository<EstadoPedido, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<EstadoPedido> listarTodos() { return findAll(); }
    default Optional<EstadoPedido> buscarPorId(Long id) { return findById(id); }
    default EstadoPedido guardar(EstadoPedido estado) { return save(estado); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}