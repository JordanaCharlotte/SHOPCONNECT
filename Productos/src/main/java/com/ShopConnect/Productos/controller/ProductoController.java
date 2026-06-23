package com.ShopConnect.Productos.controller;

import com.ShopConnect.Productos.dto.ProductoCatalogoSalidaDTO;
import com.ShopConnect.Productos.dto.ProductoCrearEntradaDTO;
import com.ShopConnect.Productos.model.Producto;
import com.ShopConnect.Productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST para gestionar productos.
@RestController
@RequestMapping("/productos")
@Tag(name = "Productos", description = "Operaciones CRUD para administrar productos.")
public class ProductoController {

    // Servicio que contiene la logica de negocio de productos.
    private final ProductoService service;

    // Inyeccion por constructor: Spring entrega una instancia de ProductoService.
    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Endpoint POST para crear un nuevo producto.
    @PostMapping
    @Operation(summary = "Crear producto", description = "Registra un nuevo producto en el catalogo.")
    @ApiResponse(responseCode = "201", description = "Producto creado correctamente.")
    @ApiResponse(responseCode = "400", description = "Datos invalidos.")
    public ResponseEntity<?> crear(@Valid @RequestBody ProductoCrearEntradaDTO dto) {
        Producto creado = service.crear(dto);
        if (creado == null) return ResponseEntity.badRequest().body("Error al crear producto");
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Endpoint GET para listar todos los productos.
    @GetMapping
    @Operation(summary = "Listar productos", description = "Retorna todos los productos registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente.")
    public ResponseEntity<List<ProductoCatalogoSalidaDTO>> listar() {
        return ResponseEntity.ok(service.listarDTO());
    }

    // Endpoint GET para buscar un producto por ID.
    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID", description = "Busca un producto usando su identificador.")
    @ApiResponse(responseCode = "200", description = "Producto encontrado.")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
    public ResponseEntity<ProductoCatalogoSalidaDTO> buscarPorId(@Parameter(description = "Identificador del producto.", example = "1") @PathVariable Long id) {
        ProductoCatalogoSalidaDTO dto = service.buscarPorIdDTO(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    // Endpoint PUT para actualizar un producto.
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente.")
    @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente.")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
    public ResponseEntity<?> actualizar(@Parameter(description = "Identificador del producto.", example = "1") @PathVariable Long id, @Valid @RequestBody ProductoCrearEntradaDTO dto) {
        Producto actualizado = service.actualizar(id, dto);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    // Endpoint DELETE para eliminar un producto.
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto por su identificador.")
    @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente.")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del producto.", example = "1") @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}