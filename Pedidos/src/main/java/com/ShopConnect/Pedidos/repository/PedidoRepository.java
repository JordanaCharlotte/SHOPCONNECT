package com.ShopConnect.Pedidos.repository;

import com.ShopConnect.Pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Pedido> listarTodos() { return findAll(); }
    default Optional<Pedido> buscarPorId(Long id) { return findById(id); }
    default Pedido guardar(Pedido pedido) { return save(pedido); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    List<Pedido> findByUsuarioId(Long usuarioId);
    List<Pedido> findByEstadoId(Long estadoId);
}