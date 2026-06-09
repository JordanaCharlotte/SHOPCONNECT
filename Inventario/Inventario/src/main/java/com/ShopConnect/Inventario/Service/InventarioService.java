package com.ShopConnect.Inventario.Service;

import com.ShopConnect.Inventario.Controller.dto.request.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.Controller.dto.response.MovimientoHistorialSalidaDTO;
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

    //Crear inventario para un producto
    public Inventario crear(Inventario inventario) {

        //Validar unico por producto
        if (inventarioRepository.findByProductoId(inventario.getProductoId()).isPresent()) {
            return null;
        }

        return inventarioRepository.save(inventario);
    }

    //Registrar movimiento (entrada/salida/ajuste)
    public MovimientoInventario mover(MovimientoInventario movimiento) {

        //Buscar inventario del producto
        Inventario inventario = inventarioRepository
                .findByProductoId(movimiento.getProductoId())
                .orElse(null);

        if (inventario == null) {
            return null;
        }

        int stockActual = inventario.getStock();

        //Sumar o restar segun el tipo de movimiento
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

        //Actualizar stock y guardar movimiento
        inventario.setStock(stockActual);
        inventarioRepository.save(inventario);

        movimiento.setFecha(LocalDateTime.now());
        return movimientoRepository.save(movimiento);
    }
        // ========== NUEVOS MÉTODOS CON DTO ==========

    //Actualizar stock usando DTO
    public MovimientoInventario actualizarStockConDTO(InventarioModificarEntradaDTO dto) {
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProductoId(dto.getProductoId());
        movimiento.setCantidad(dto.getStock());
        movimiento.setTipo("AJUSTE");
        return mover(movimiento);
    }

    //Ver historial como DTO (sin datos internos)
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