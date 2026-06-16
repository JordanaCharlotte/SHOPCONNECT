package com.ShopConnect.Pagos.controller;

import com.ShopConnect.Pagos.model.Pago;
import com.ShopConnect.Pagos.model.TransaccionPago;
import com.ShopConnect.Pagos.service.PagoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
@Tag(name = "Pagos", description = "API para gestionar pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    @Operation(summary = "Listar todos los pagos", description = "Retorna una lista de todos los pagos registrados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de pagos obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Pago.class)))
    })
    public List<Pago> listar() {
        return pagoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pago por ID", description = "Retorna un pago específico según su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pago encontrado",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Pago.class))),
        @ApiResponse(responseCode = "404", description = "Pago no encontrado", content = @Content)
    })
    public Pago obtener(@Parameter(description = "ID del pago", required = true) @PathVariable Long id) {
        return pagoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo pago", description = "Crea un nuevo pago asociado a un método de pago")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pago creado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Pago.class))),
        @ApiResponse(responseCode = "400", description = "Método de pago no encontrado", content = @Content)
    })
    public Pago crear(
            @RequestBody Pago pago,
            @Parameter(description = "ID del método de pago", required = true) @RequestParam Long metodoId) {
        return pagoService.crear(pago, metodoId);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un pago", description = "Elimina un pago por su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Pago eliminado exitosamente", content = @Content),
        @ApiResponse(responseCode = "404", description = "Pago no encontrado", content = @Content)
    })
    public void eliminar(@Parameter(description = "ID del pago", required = true) @PathVariable Long id) {
        pagoService.eliminar(id);
    }

    @PostMapping("/{id}/transacciones")
    @Operation(summary = "Registrar una transacción de pago", description = "Registra una transacción asociada a un pago")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transacción registrada exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = TransaccionPago.class))),
        @ApiResponse(responseCode = "404", description = "Pago no encontrado", content = @Content)
    })
    public TransaccionPago registrarTransaccion(
            @Parameter(description = "ID del pago", required = true) @PathVariable Long id,
            @RequestBody TransaccionPago transaccion) {
        return pagoService.registrarTransaccion(id, transaccion);
    }

    @GetMapping("/pedido/{pedidoId}")
    @Operation(summary = "Buscar pagos por pedido", description = "Retorna todos los pagos asociados a un pedido")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de pagos obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Pago.class)))
    })
    public List<Pago> buscarPorPedido(@Parameter(description = "ID del pedido", required = true) @PathVariable Long pedidoId) {
        return pagoService.buscarPorPedido(pedidoId);
    }
}