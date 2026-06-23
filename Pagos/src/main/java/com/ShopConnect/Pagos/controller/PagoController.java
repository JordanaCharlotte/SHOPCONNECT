package com.ShopConnect.Pagos.controller;

import com.ShopConnect.Pagos.dto.PagoRequestDTO;
import com.ShopConnect.Pagos.dto.PagoResponseDTO;
import com.ShopConnect.Pagos.model.Pago;
import com.ShopConnect.Pagos.model.TransaccionPago;
import com.ShopConnect.Pagos.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST para gestionar pagos.
@RestController
@RequestMapping("/pagos")
@Tag(name = "Pagos", description = "Operaciones CRUD para administrar pagos.")
public class PagoController {

    // Servicio que contiene la logica de negocio de pagos.
    private final PagoService service;

    // Inyeccion por constructor: Spring entrega una instancia de PagoService.
    public PagoController(PagoService service) {
        this.service = service;
    }

    // Endpoint POST para crear un nuevo pago.
    @PostMapping
    @Operation(summary = "Crear pago", description = "Registra un nuevo pago para un pedido.")
    @ApiResponse(responseCode = "201", description = "Pago creado correctamente.")
    @ApiResponse(responseCode = "400", description = "Datos invalidos.")
    public ResponseEntity<?> crear(@Valid @RequestBody PagoRequestDTO dto) {
        Pago creado = service.crear(dto);
        if (creado == null) return ResponseEntity.badRequest().body("Error al crear pago");
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Endpoint GET para listar todos los pagos.
    @GetMapping
    @Operation(summary = "Listar pagos", description = "Retorna todos los pagos registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente.")
    public ResponseEntity<List<Pago>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Endpoint GET para buscar un pago por ID.
    @GetMapping("/{id}")
    @Operation(summary = "Buscar pago por ID", description = "Busca un pago usando su identificador.")
    @ApiResponse(responseCode = "200", description = "Pago encontrado.")
    @ApiResponse(responseCode = "404", description = "Pago no encontrado.")
    public ResponseEntity<PagoResponseDTO> buscarPorId(@Parameter(description = "Identificador del pago.", example = "1") @PathVariable Long id) {
        PagoResponseDTO dto = service.buscarPorIdDTO(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    // Endpoint GET para buscar pagos por pedido.
    @GetMapping("/pedido/{pedidoId}")
    @Operation(summary = "Buscar pagos por pedido", description = "Busca todos los pagos de un pedido.")
    @ApiResponse(responseCode = "200", description = "Pagos encontrados.")
    public ResponseEntity<List<Pago>> buscarPorPedido(@Parameter(description = "Identificador del pedido.", example = "1") @PathVariable Long pedidoId) {
        return ResponseEntity.ok(service.buscarPorPedido(pedidoId));
    }

    // Endpoint POST para registrar una transaccion.
    @PostMapping("/transaccion")
    @Operation(summary = "Registrar transaccion", description = "Registra una transaccion asociada a un pago.")
    @ApiResponse(responseCode = "201", description = "Transaccion registrada correctamente.")
    @ApiResponse(responseCode = "404", description = "Pago no encontrado.")
    public ResponseEntity<?> registrarTransaccion(@Valid @RequestBody TransaccionPago transaccion) {
        TransaccionPago resultado = service.registrarTransaccion(transaccion);
        if (resultado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    // Endpoint DELETE para eliminar un pago.
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar pago", description = "Elimina un pago por su identificador.")
    @ApiResponse(responseCode = "204", description = "Pago eliminado correctamente.")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del pago.", example = "1") @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}