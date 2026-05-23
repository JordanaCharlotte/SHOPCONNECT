package com.ShopConnect.Inventario.Controller;

import com.ShopConnect.Inventario.Model.*;
import com.ShopConnect.Inventario.Service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @PostMapping
    public Inventario crear(@RequestBody Inventario inventario) {
        return inventarioService.crear(inventario);
    }

    @PostMapping("/movimiento")
    public MovimientoInventario mover(@RequestBody MovimientoInventario movimiento) {
        return inventarioService.mover(movimiento);
    }
    
}