package com.ShopConnect.Productos.Controller;

import com.ShopConnect.Productos.Model.*;
import com.ShopConnect.Productos.Service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController //ESTA CLASE MANEJA LAS PETICIONES HTTP (API REST)
@RequestMapping("/productos") //Ruta base para todos los endpoints
public class ProductoController {

    @Autowired
    private ProductoService productoService; //Conecta con la logica del negocio

    //Metodo para listar productos (puede filtrar por nombre, categoria o marca)
    @GetMapping
    public List<Producto> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long marcaId) {
        return productoService.listar(nombre, categoriaId, marcaId);
    }

    //Metodo para crear un producto
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Producto producto,
                                   @RequestParam Long categoriaId,
                                   @RequestParam Long marcaId) {

        Producto nuevo = productoService.crear(producto, categoriaId, marcaId);

        //Si algo falla (validaciones o datos incorrectos), devuelve error
        if (nuevo == null) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Datos inválidos",
                           "detalle", "Revisa nombre, sku, precio, stock, categoría o marca")
            );
        }

        //Si todo esta bien, devuelve
        return ResponseEntity.ok(nuevo);
    }

    // Metodo para actualizar un producto usando su ID
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @RequestBody Producto producto) {

        Producto actualizado = productoService.actualizar(id, producto);

        // Si los datos no cumplen las reglas, devuelve error
        if (actualizado == null) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Datos inválidos",
                           "detalle", "Precio debe ser mayor a 0, stock no negativo, nombre y sku obligatorios")
            );
        }

        return ResponseEntity.ok(actualizado);
    }

    // Metodo para eliminar un producto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        boolean eliminado = productoService.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "No encontrado",
                           "detalle", "El producto no existe")
            );
        }

        // Si se elimina correctamente, confirma la accion
        return ResponseEntity.ok(
                Map.of("mensaje", "Producto eliminado correctamente")
        );
    }

    // Metodo para crear una categoria
    @PostMapping("/categorias")
    public Categoria crearCategoria(@RequestBody Categoria categoria) {
        return productoService.crearCategoria(categoria);
    }

    // Metodo para crear una marca
    @PostMapping("/marcas")
    public Marca crearMarca(@RequestBody Marca marca) {
        return productoService.crearMarca(marca);
    }
        // Metodo para listar todas las categorias
    @GetMapping("/categorias")
    public List<Categoria> listarCategorias() {
        return productoService.listarCategorias();
    }

    // Metodo para listar todas las marcas
    @GetMapping("/marcas")
    public List<Marca> listarMarcas() {
        return productoService.listarMarcas();
    }
}