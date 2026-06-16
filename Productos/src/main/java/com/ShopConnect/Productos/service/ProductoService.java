package com.ShopConnect.Productos.service;

import com.ShopConnect.Productos.model.Categoria;
import com.ShopConnect.Productos.model.Marca;
import com.ShopConnect.Productos.model.Producto;
import com.ShopConnect.Productos.repository.CategoriaRepository;
import com.ShopConnect.Productos.repository.MarcaRepository;
import com.ShopConnect.Productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    public List<Producto> listar(String nombre, Long categoriaId, Long marcaId) {
        if (nombre != null) {
            return productoRepository.findByNombreContaining(nombre);
        }
        if (categoriaId != null) {
            return productoRepository.findByCategoriaId(categoriaId);
        }
        if (marcaId != null) {
            return productoRepository.findByMarcaId(marcaId);
        }
        return productoRepository.findAll();
    }

    public Producto crear(Producto producto, Long categoriaId, Long marcaId) {
        if (!validarProducto(producto)) return null;
        if (productoRepository.existsBySku(producto.getSku())) return null;

        Categoria categoria = categoriaRepository.findById(categoriaId).orElse(null);
        Marca marca = marcaRepository.findById(marcaId).orElse(null);

        if (categoria == null || marca == null) return null;

        producto.setCategoria(categoria);
        producto.setMarca(marca);
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto producto = productoRepository.findById(id).orElse(null);
        if (producto == null) return null;
        if (!validarProducto(datos)) return null;

        producto.setNombre(datos.getNombre());
        producto.setSku(datos.getSku());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        return productoRepository.save(producto);
    }

    public boolean eliminar(Long id) {
        Producto producto = productoRepository.findById(id).orElse(null);
        if (producto == null) return false;
        productoRepository.delete(producto);
        return true;
    }

    private boolean validarProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().isBlank()) return false;
        if (p.getSku() == null || p.getSku().isBlank()) return false;
        if (p.getPrecio() <= 0) return false;
        if (p.getStock() < 0) return false;
        return true;
    }

    public Categoria crearCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Marca crearMarca(Marca marca) {
        return marcaRepository.save(marca);
    }

    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public List<Marca> listarMarcas() {
        return marcaRepository.findAll();
    }

    // === MÉTODO AGREGADO PARA SOLUCIONAR EL ERROR ===
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }
}