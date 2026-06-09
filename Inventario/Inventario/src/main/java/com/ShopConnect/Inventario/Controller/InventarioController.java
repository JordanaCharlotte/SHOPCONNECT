package com.ShopConnect.Inventario.Controller;


import com.ShopConnect.Inventario.Controller.dto.request.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.Controller.dto.response.MovimientoHistorialSalidaDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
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
        // ========== NUEVOS ENDPOINTS CON DTO ==========

    @PutMapping("/stock")
    public ResponseEntity<MovimientoInventario> actualizarStock(@RequestBody InventarioModificarEntradaDTO dto) {
        MovimientoInventario resultado = inventarioService.actualizarStockConDTO(dto);
        if (resultado == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/historial")
    public ResponseEntity<List<MovimientoHistorialSalidaDTO>> obtenerHistorial() {
        return ResponseEntity.ok(inventarioService.obtenerHistorialDTO());
    }
    
}