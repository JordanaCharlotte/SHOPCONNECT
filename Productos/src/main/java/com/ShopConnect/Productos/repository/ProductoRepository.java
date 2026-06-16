package com.ShopConnect.Productos.repository;

import com.ShopConnect.Productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Producto> listarTodos() { return findAll(); }
    default Optional<Producto> buscarPorId(Long id) { return findById(id); }
    default Producto guardar(Producto producto) { return save(producto); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }

    List<Producto> findByCategoriaId(Long categoriaId);
    List<Producto> findByMarcaId(Long marcaId);
    List<Producto> findByNombreContaining(String nombre);
    boolean existsBySku(String sku);
}