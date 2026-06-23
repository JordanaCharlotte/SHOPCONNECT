package com.ShopConnect.Pedidos.controller;

import com.ShopConnect.Pedidos.dto.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.dto.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.model.Pedido;
import com.ShopConnect.Pedidos.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST para gestionar pedidos.
@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "Operaciones CRUD para administrar pedidos.")
public class PedidoController {

    // Servicio que contiene la logica de negocio de pedidos.
    private final PedidoService service;

    // Inyeccion por constructor: Spring entrega una instancia de PedidoService.
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    // Endpoint POST para crear un nuevo pedido.
    @PostMapping
    @Operation(summary = "Crear pedido", description = "Crea un nuevo pedido con sus detalles.")
    @ApiResponse(responseCode = "201", description = "Pedido creado correctamente.")
    @ApiResponse(responseCode = "400", description = "Datos invalidos.")
    public ResponseEntity<?> crear(@Valid @RequestBody PedidoCrearEntradaDTO dto) {
        Pedido creado = service.crear(dto);
        if (creado == null) return ResponseEntity.badRequest().body("Error al crear pedido");
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Endpoint GET para listar todos los pedidos.
    @GetMapping
    @Operation(summary = "Listar pedidos", description = "Retorna todos los pedidos registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente.")
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Endpoint GET para buscar un pedido por ID.
    @GetMapping("/{id}")
    @Operation(summary = "Buscar pedido por ID", description = "Busca un pedido usando su identificador.")
    @ApiResponse(responseCode = "200", description = "Pedido encontrado.")
    @ApiResponse(responseCode = "404", description = "Pedido no encontrado.")
    public ResponseEntity<PedidoResumenSalidaDTO> buscarPorId(@Parameter(description = "Identificador del pedido.", example = "1") @PathVariable Long id) {
        PedidoResumenSalidaDTO dto = service.buscarPorIdDTO(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    // Endpoint GET para buscar pedidos por usuario.
    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar pedidos por usuario", description = "Busca todos los pedidos de un usuario.")
    @ApiResponse(responseCode = "200", description = "Pedidos encontrados.")
    public ResponseEntity<List<Pedido>> buscarPorUsuario(@Parameter(description = "Identificador del usuario.", example = "1") @PathVariable Long usuarioId) {
        return ResponseEntity.ok(service.buscarPorUsuario(usuarioId));
    }

    // Endpoint PUT para actualizar el estado de un pedido.
    @PutMapping("/{id}/estado")
    @Operation(summary = "Actualizar estado", description = "Actualiza el estado de un pedido.")
    @ApiResponse(responseCode = "200", description = "Estado actualizado correctamente.")
    @ApiResponse(responseCode = "404", description = "Pedido no encontrado.")
    public ResponseEntity<?> actualizarEstado(@Parameter(description = "Identificador del pedido.", example = "1") @PathVariable Long id, @RequestParam Long estadoId) {
        Pedido actualizado = service.actualizarEstado(id, estadoId);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    // Endpoint DELETE para eliminar un pedido.
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar pedido", description = "Elimina un pedido por su identificador.")
    @ApiResponse(responseCode = "204", description = "Pedido eliminado correctamente.")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del pedido.", example = "1") @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}