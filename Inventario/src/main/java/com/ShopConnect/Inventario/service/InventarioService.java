package com.ShopConnect.Inventario.service;

import com.ShopConnect.Inventario.dto.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.dto.MovimientoHistorialSalidaDTO;
import com.ShopConnect.Inventario.model.Inventario;
import com.ShopConnect.Inventario.model.MovimientoInventario;
import com.ShopConnect.Inventario.repository.InventarioRepository;
import com.ShopConnect.Inventario.repository.MovimientoInventarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

// Marca la clase como componente de negocio para que Spring pueda inyectarla.
@Service
public class InventarioService {

    // Logger para registrar eventos del servicio.
    private static final Logger log = LoggerFactory.getLogger(InventarioService.class);

    // Repositorios JPA usados para acceder a las tablas.
    private final InventarioRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    // Inyeccion por constructor de los repositorios.
    public InventarioService(InventarioRepository inventarioRepository, MovimientoInventarioRepository movimientoRepository) {
        this.inventarioRepository = inventarioRepository;
        this.movimientoRepository = movimientoRepository;
    }

    // Lista todos los inventarios registrados.
    public List<Inventario> listarTodos() {
        log.info("[InventarioService] Listando todos los inventarios");
        return inventarioRepository.findAll();
    }

    // Busca un inventario por su identificador.
    public Inventario buscarPorId(Long id) {
        log.info("[InventarioService] Buscando inventario id: {}", id);
        return inventarioRepository.findById(id).orElse(null);
    }

    // Crea un nuevo inventario.
    @Transactional
    public Inventario crear(Inventario inventario) {
        log.info("[InventarioService] Creando inventario para productoId: {}", inventario.getProductoId());
        return inventarioRepository.save(inventario);
    }

    // Registra un movimiento de inventario (entrada, salida, ajuste).
    @Transactional
    public MovimientoInventario mover(MovimientoInventario movimiento) {
        log.info("[InventarioService] Procesando movimiento para productoId: {}", movimiento.getProductoId());
        Inventario inventario = inventarioRepository.findByProductoId(movimiento.getProductoId()).orElse(null);
        if (inventario == null) {
            log.warn("[InventarioService] Inventario no encontrado para productoId: {}", movimiento.getProductoId());
            return null;
        }
        int stockActual = inventario.getStock();
        switch (movimiento.getTipo()) {
            case "ENTRADA":
                stockActual += movimiento.getCantidad();
                break;
            case "SALIDA":
                if (stockActual < movimiento.getCantidad()) {
                    log.warn("[InventarioService] Stock insuficiente");
                    return null;
                }
                stockActual -= movimiento.getCantidad();
                break;
            case "AJUSTE":
                stockActual = movimiento.getCantidad();
                break;
            default:
                log.warn("[InventarioService] Tipo de movimiento desconocido: {}", movimiento.getTipo());
                return null;
        }
        inventario.setStock(stockActual);
        inventarioRepository.save(inventario);
        movimiento.setFecha(LocalDateTime.now());
        return movimientoRepository.save(movimiento);
    }

    // Actualiza el stock usando un DTO.
    @Transactional
    public MovimientoInventario actualizarStockConDTO(InventarioModificarEntradaDTO dto) {
        log.info("[InventarioService] Actualizando stock para productoId: {}", dto.getProductoId());
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProductoId(dto.getProductoId());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipoMovimiento());
        return mover(movimiento);
    }

    // Obtiene el historial de movimientos.
    public List<MovimientoHistorialSalidaDTO> obtenerHistorialDTO() {
        log.info("[InventarioService] Obteniendo historial de movimientos");
        return movimientoRepository.findAll().stream()
                .map(m -> new MovimientoHistorialSalidaDTO(
                        m.getId(),
                        m.getTipo(),
                        m.getCantidad(),
                        m.getFecha()
                ))
                .collect(Collectors.toList());
    }

    // Elimina un inventario por su identificador.
    @Transactional
    public void eliminar(Long id) {
        log.info("[InventarioService] Eliminando inventario id: {}", id);
        inventarioRepository.deleteById(id);
    }
}