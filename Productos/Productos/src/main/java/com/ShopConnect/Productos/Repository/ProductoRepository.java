package com.ShopConnect.Productos.Repository;

import com.ShopConnect.Productos.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoriaId(Long categoriaId);
    List<Producto> findByMarcaId(Long marcaId);
    List<Producto> findByNombreContaining(String nombre);

    boolean existsBySku(String sku);
}