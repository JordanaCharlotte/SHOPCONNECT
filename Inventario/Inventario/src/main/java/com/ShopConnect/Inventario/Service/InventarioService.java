package com.ShopConnect.Inventario.Service;

import com.ShopConnect.Inventario.dto.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.dto.MovimientoHistorialSalidaDTO;
import java.util.List;
import java.util.stream.Collectors;
import com.ShopConnect.Inventario.Model.*;
import com.ShopConnect.Inventario.Repository.*;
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

        // validar único por producto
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
                    return null; // stock insuficiente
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
        // ========== NUEVOS MÉTODOS CON DTO ==========

    public MovimientoInventario actualizarStockConDTO(InventarioModificarEntradaDTO dto) {
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProductoId(dto.getProductoId());
        movimiento.setCantidad(dto.getStock());
        movimiento.setTipo("AJUSTE");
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
}