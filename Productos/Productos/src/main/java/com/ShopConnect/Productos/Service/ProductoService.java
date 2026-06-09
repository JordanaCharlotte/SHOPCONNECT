package com.ShopConnect.Productos.Service;

import com.ShopConnect.Productos.Model.*;
import com.ShopConnect.Productos.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    //Listar productos (con y sin filtros)
    // Si no recibe ningun filtro, devuelve TODOS los productos
    public List<Producto> listar(String nombre, Long categoriaId, Long marcaId) {

        //Si viene nombre, buscar por nombre
        if (nombre != null) {
            return productoRepository.findByNombreContaining(nombre);
        }

        //Si viene categoria, buscar por categoria
        if (categoriaId != null) {
            return productoRepository.findByCategoriaId(categoriaId);
        }

        //Si viene marca, buscar por marca
        if (marcaId != null) {
            return productoRepository.findByMarcaId(marcaId);
        }

        //Si no viene nada, listar todos los productos
        return productoRepository.findAll();
    }

    //Crear producto (validaciones incluidas)
    public Producto crear(Producto producto, Long categoriaId, Long marcaId) {

        //Validar que los datos sean correctos
        if (!validarProducto(producto)) return null;

        //Validar que el SKU no este repetido

        if (productoRepository.existsBySku(producto.getSku())) return null;

        //Buscar la categoria y la marca en la base de datos
        Categoria categoria = categoriaRepository.findById(categoriaId).orElse(null);
        Marca marca = marcaRepository.findById(marcaId).orElse(null);

        //Si no existen, cancelar
        // No se puede crear un producto sin categoria o sin marca
        if (categoria == null || marca == null) return null;

        //Asignar categoria y marca al producto
        producto.setCategoria(categoria);
        producto.setMarca(marca);

        //Guardar en la base de datos 
        return productoRepository.save(producto);
    }

    //Actualizar producto, devuelve el producto actualizado o null si no existe o hay un error
    public Producto actualizar(Long id, Producto datos) {

        //Primero se busca el producto en la BDD por su ID
        Producto producto = productoRepository.findById(id).orElse(null);

        //Si el producto no existe, cancelar
        if (producto == null) return null;

        //Validar si los nuevos datos son correctos
        if (!validarProducto(datos)) return null;
    
        //Actualizar los campos del producto
        producto.setNombre(datos.getNombre());
        producto.setSku(datos.getSku());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());

        //Guardar los cambios en la BDD
        return productoRepository.save(producto);
    }

    //Eliminar producto, devuelve true si se elimino correctamente y dalse si no existia
    public boolean eliminar(Long id) {

        //Buscar el producto en la BDD por su ID
        Producto producto = productoRepository.findById(id).orElse(null);

        //Si el producto no existe devolver false
        if (producto == null) return false;

        //Eliminar producto de la BDD
        productoRepository.delete(producto);

        //Devolver true indicando que se elimino
        return true;
    }

    //Validar producto 
    private boolean validarProducto(Producto p) {

        //El nombre puede estar vacio
        if (p.getNombre() == null || p.getNombre().isBlank()) return false;

        //El SKU no puede estar vacio
        if (p.getSku() == null || p.getSku().isBlank()) return false;

        //El precio debe ser mayor que 0
        if (p.getPrecio() <= 0) return false;

        //El stock no puede ser negativo
        if (p.getStock() < 0) return false;

        //Si paso todas las validaciones el producto es valido
        return true;
    }
    //Crear categoria, se guarda en la BDD y devuelve una categoria creada con su ID
    public Categoria crearCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    //Crear marca, se guarda en la BDD y devuelve la marca con el ID generado
    public Marca crearMarca(Marca marca) {
        return marcaRepository.save(marca);
    }
    //Listar categorias, devuelve una lista con todas las categorias de la BDD
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }
    //Listar marcas, devuelve una lista con todas las marcas de la BDD
    public List<Marca> listarMarcas() {
        return marcaRepository.findAll();
    }
}