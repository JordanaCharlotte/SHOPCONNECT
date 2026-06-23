package com.ShopConnect.Productos.service;

import com.ShopConnect.Productos.dto.ProductoCatalogoSalidaDTO;
import com.ShopConnect.Productos.dto.ProductoCrearEntradaDTO;
import com.ShopConnect.Productos.model.Producto;
import com.ShopConnect.Productos.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

// Marca la clase como componente de negocio para que Spring pueda inyectarla.
@Service
public class ProductoService {

    // Logger para registrar eventos del servicio.
    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    // Repositorio JPA usado para acceder a la tabla PRODUCTOS.
    private final ProductoRepository productoRepository;

    // Inyeccion por constructor del repositorio.
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Crea un nuevo producto a partir de un DTO.
    @Transactional
    public Producto crear(ProductoCrearEntradaDTO dto) {
        log.info("[ProductoService] Creando producto: {}", dto.getNombre());
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setSku(dto.getSku());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        return productoRepository.save(producto);
    }

    // Lista todos los productos como DTOs.
    public List<ProductoCatalogoSalidaDTO> listarDTO() {
        log.info("[ProductoService] Listando productos DTO");
        return productoRepository.findAll().stream()
                .map(this::convertirACatalogoDTO)
                .collect(Collectors.toList());
    }

    // Busca un producto por su identificador y lo convierte a DTO.
    public ProductoCatalogoSalidaDTO buscarPorIdDTO(Long id) {
        log.info("[ProductoService] Buscando producto por ID: {}", id);
        return productoRepository.findById(id)
                .map(this::convertirACatalogoDTO)
                .orElse(null);
    }

    // Actualiza los datos de un producto existente.
    @Transactional
    public Producto actualizar(Long id, ProductoCrearEntradaDTO dto) {
        log.info("[ProductoService] Actualizando producto ID: {}", id);
        Producto producto = productoRepository.findById(id).orElse(null);
        if (producto == null) return null;
        producto.setNombre(dto.getNombre());
        producto.setSku(dto.getSku());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        return productoRepository.save(producto);
    }

    // Elimina un producto por su identificador.
    @Transactional
    public void eliminar(Long id) {
        log.info("[ProductoService] Eliminando producto ID: {}", id);
        productoRepository.deleteById(id);
    }

    // Convierte una entidad Producto en DTO de catalogo.
    private ProductoCatalogoSalidaDTO convertirACatalogoDTO(Producto producto) {
        ProductoCatalogoSalidaDTO dto = new ProductoCatalogoSalidaDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setSku(producto.getSku());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        return dto;
    }
}