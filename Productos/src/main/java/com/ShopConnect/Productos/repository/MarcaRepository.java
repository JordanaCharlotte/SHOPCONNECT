package com.ShopConnect.Productos.repository;

import com.ShopConnect.Productos.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long> {

    // Métodos semánticos: encapsulan el uso directo de JpaRepository
    default List<Marca> listarTodos() { return findAll(); }
    default Optional<Marca> buscarPorId(Long id) { return findById(id); }
    default Marca guardar(Marca marca) { return save(marca); }
    default boolean existePorId(Long id) { return existsById(id); }
    default void eliminarPorId(Long id) { deleteById(id); }
}