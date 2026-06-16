package com.ShopConnect.Productos.controller;

import com.ShopConnect.Productos.model.Categoria;
import com.ShopConnect.Productos.model.Marca;
import com.ShopConnect.Productos.model.Producto;
import com.ShopConnect.Productos.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/productos")
@Tag(name = "Productos", description = "API para gestionar el catálogo de productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar productos", description = "Lista productos con filtros opcionales por nombre, categoría o marca")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de productos obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class)))
    })
    public ResponseEntity<List<Producto>> listar(
            @Parameter(description = "Nombre del producto para filtrar") @RequestParam(required = false) String nombre,
            @Parameter(description = "ID de la categoría para filtrar") @RequestParam(required = false) Long categoriaId,
            @Parameter(description = "ID de la marca para filtrar") @RequestParam(required = false) Long marcaId) {
        return ResponseEntity.ok(productoService.listar(nombre, categoriaId, marcaId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID", description = "Retorna un producto específico según su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto encontrado",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado", content = @Content)
    })
    public ResponseEntity<Producto> obtener(@Parameter(description = "ID del producto", required = true) @PathVariable Long id) {
        Producto producto = productoService.obtenerPorId(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo producto", description = "Crea un nuevo producto en el catálogo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto creado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content)
    })
    public ResponseEntity<?> crear(
            @RequestBody Producto producto,
            @Parameter(description = "ID de la categoría", required = true) @RequestParam Long categoriaId,
            @Parameter(description = "ID de la marca", required = true) @RequestParam Long marcaId) {
        Producto nuevo = productoService.crear(producto, categoriaId, marcaId);
        if (nuevo == null) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Datos inválidos", "detalle", "Revisa nombre, sku, precio, stock, categoría o marca")
            );
        }
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto", description = "Actualiza los datos de un producto existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado", content = @Content)
    })
    public ResponseEntity<?> actualizar(
            @Parameter(description = "ID del producto", required = true) @PathVariable Long id,
            @RequestBody Producto producto) {
        Producto actualizado = productoService.actualizar(id, producto);
        if (actualizado == null) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Datos inválidos", "detalle", "Precio debe ser mayor a 0, stock no negativo")
            );
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto", description = "Elimina un producto del catálogo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto eliminado exitosamente", content = @Content),
        @ApiResponse(responseCode = "400", description = "Producto no encontrado", content = @Content)
    })
    public ResponseEntity<?> eliminar(@Parameter(description = "ID del producto", required = true) @PathVariable Long id) {
        boolean eliminado = productoService.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "No encontrado", "detalle", "El producto no existe")
            );
        }
        return ResponseEntity.ok(Map.of("mensaje", "Producto eliminado correctamente"));
    }

    @PostMapping("/categorias")
    @Operation(summary = "Crear una nueva categoría", description = "Crea una nueva categoría de productos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Categoría creada exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Categoria.class)))
    })
    public ResponseEntity<Categoria> crearCategoria(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(productoService.crearCategoria(categoria));
    }

    @PostMapping("/marcas")
    @Operation(summary = "Crear una nueva marca", description = "Crea una nueva marca de productos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Marca creada exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Marca.class)))
    })
    public ResponseEntity<Marca> crearMarca(@RequestBody Marca marca) {
        return ResponseEntity.ok(productoService.crearMarca(marca));
    }

    @GetMapping("/categorias")
    @Operation(summary = "Listar todas las categorías", description = "Retorna una lista de todas las categorías")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de categorías obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Categoria.class)))
    })
    public ResponseEntity<List<Categoria>> listarCategorias() {
        return ResponseEntity.ok(productoService.listarCategorias());
    }

    @GetMapping("/marcas")
    @Operation(summary = "Listar todas las marcas", description = "Retorna una lista de todas las marcas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de marcas obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Marca.class)))
    })
    public ResponseEntity<List<Marca>> listarMarcas() {
        return ResponseEntity.ok(productoService.listarMarcas());
    }
}