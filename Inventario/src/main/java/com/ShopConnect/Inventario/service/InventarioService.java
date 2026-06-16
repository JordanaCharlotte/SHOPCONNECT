package com.ShopConnect.Inventario.service;

import com.ShopConnect.Inventario.dto.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.dto.MovimientoHistorialSalidaDTO;
import java.util.List;
import java.util.stream.Collectors;
import com.ShopConnect.Inventario.model.*;
import com.ShopConnect.Inventario.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Autowired
    private MovimientoInventarioRepository movimientoRepository;

    public Inventario crear(Inventario inventario) {
        if (inventarioRepository.findByProductoId(inventario.getProductoId()).isPresent()) {
            return null;
        }
        return inventarioRepository.save(inventario);
    }

    public MovimientoInventario mover(MovimientoInventario movimiento) {
        Inventario inventario = inventarioRepository
                .findByProductoId(movimiento.getProductoId())
                .orElse(null);

        if (inventario == null) {
            return null;
        }

        int stockActual = inventario.getStock();

        switch (movimiento.getTipo()) {
            case "ENTRADA":
                stockActual += movimiento.getCantidad();
                break;
            case "SALIDA":
                if (stockActual < movimiento.getCantidad()) {
                    return null;
                }
                stockActual -= movimiento.getCantidad();
                break;
            case "AJUSTE":
                stockActual = movimiento.getCantidad();
                break;
        }

        inventario.setStock(stockActual);
        inventarioRepository.save(inventario);

        movimiento.setFecha(LocalDateTime.now());
        return movimientoRepository.save(movimiento);
    }
    
    public MovimientoInventario actualizarStockConDTO(InventarioModificarEntradaDTO dto) {
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProductoId(dto.getProductoId());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipoMovimiento());
        return mover(movimiento);
    }

    public List<MovimientoHistorialSalidaDTO> obtenerHistorialDTO() {
        List<MovimientoInventario> movimientos = movimientoRepository.findAll();
        return movimientos.stream()
            .map(m -> new MovimientoHistorialSalidaDTO(
                m.getId(),
                m.getTipo(),
                m.getCantidad(),
                m.getFecha()
            ))
            .collect(Collectors.toList());
    }
    public void eliminar(Long id) {
        if (!inventarioRepository.existePorId(id)) {
            throw new RuntimeException("Inventario no encontrado con id: " + id);
        }
        inventarioRepository.eliminarPorId(id);
    }


}