package com.ShopConnect.Inventario.Service;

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
}