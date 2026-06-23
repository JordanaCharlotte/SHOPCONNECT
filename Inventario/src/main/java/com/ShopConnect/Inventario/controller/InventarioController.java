package com.ShopConnect.Inventario.controller;

import com.ShopConnect.Inventario.dto.InventarioModificarEntradaDTO;
import com.ShopConnect.Inventario.dto.MovimientoHistorialSalidaDTO;
import com.ShopConnect.Inventario.model.Inventario;
import com.ShopConnect.Inventario.model.MovimientoInventario;
import com.ShopConnect.Inventario.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

// Expone los endpoints REST para gestionar el inventario.
@RestController
@RequestMapping("/inventario")
@Tag(name = "Inventario", description = "Operaciones CRUD para administrar el inventario de productos.")
public class InventarioController {

    private final InventarioService service;

    // Inyeccion por constructor: Spring entrega una instancia de InventarioService.
    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar inventarios", description = "Retorna todos los inventarios registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente.")
    public ResponseEntity<List<Inventario>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar inventario por ID", description = "Busca un inventario usando su identificador.")
    @ApiResponse(responseCode = "200", description = "Inventario encontrado.")
    @ApiResponse(responseCode = "404", description = "Inventario no encontrado.")
    public ResponseEntity<?> buscarPorId(@Parameter(description = "Identificador del inventario.", example = "1") @PathVariable Long id) {
        Inventario inventario = service.buscarPorId(id);
        if (inventario == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(inventario);
    }

    @PostMapping
    @Operation(summary = "Crear inventario", description = "Registra un nuevo inventario para un producto.")
    @ApiResponse(responseCode = "201", description = "Inventario creado correctamente.")
    @ApiResponse(responseCode = "409", description = "Ya existe inventario para este producto.")
    public ResponseEntity<?> crear(@Valid @RequestBody Inventario inventario) {
        Inventario creado = service.crear(inventario);
        if (creado == null) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Ya existe inventario para este producto"));
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PostMapping("/movimiento")
    @Operation(summary = "Registrar movimiento", description = "Registra una entrada, salida o ajuste de inventario.")
    @ApiResponse(responseCode = "201", description = "Movimiento registrado correctamente.")
    @ApiResponse(responseCode = "400", description = "Stock insuficiente o datos invalidos.")
    public ResponseEntity<?> mover(@Valid @RequestBody MovimientoInventario movimiento) {
        MovimientoInventario resultado = service.mover(movimiento);
        if (resultado == null) return ResponseEntity.badRequest().body(Map.of("error", "Stock insuficiente o inventario no encontrado"));
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @PutMapping("/stock")
    @Operation(summary = "Actualizar stock", description = "Actualiza el stock de un producto usando un DTO de entrada.")
    @ApiResponse(responseCode = "200", description = "Stock actualizado correctamente.")
    public ResponseEntity<?> actualizarStock(@Valid @RequestBody InventarioModificarEntradaDTO dto) {
        MovimientoInventario resultado = service.actualizarStockConDTO(dto);
        if (resultado == null) return ResponseEntity.badRequest().body(Map.of("error", "Error al actualizar stock"));
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/historial")
    @Operation(summary = "Obtener historial", description = "Retorna el historial de todos los movimientos de inventario.")
    @ApiResponse(responseCode = "200", description = "Historial obtenido correctamente.")
    public ResponseEntity<List<MovimientoHistorialSalidaDTO>> obtenerHistorial() {
        return ResponseEntity.ok(service.obtenerHistorialDTO());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar inventario", description = "Elimina un inventario por su identificador.")
    @ApiResponse(responseCode = "204", description = "Inventario eliminado correctamente.")
    public ResponseEntity<?> eliminar(@Parameter(description = "Identificador del inventario.", example = "1") @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}