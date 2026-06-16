package com.ShopConnect.Productos.service;

import com.ShopConnect.Productos.model.Categoria;
import com.ShopConnect.Productos.model.Marca;
import com.ShopConnect.Productos.model.Producto;
import com.ShopConnect.Productos.repository.CategoriaRepository;
import com.ShopConnect.Productos.repository.MarcaRepository;
import com.ShopConnect.Productos.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private MarcaRepository marcaRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto;
    private Categoria categoria;
    private Marca marca;

    @BeforeEach
    void setUp() {
        categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNombre("Electrónica");
        categoria.setActiva(true);

        marca = new Marca();
        marca.setId(1L);
        marca.setNombre("Samsung");

        producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Smart TV 55");
        producto.setSku("TV-001");
        producto.setPrecio(599990.0);
        producto.setStock(10);
        producto.setCategoria(categoria);
        producto.setMarca(marca);
    }

    // ===== TEST: CREAR PRODUCTO =====
    @Test
    void crear_CuandoDatosValidos_DeberiaCrearProducto() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));
        when(marcaRepository.findById(1L)).thenReturn(Optional.of(marca));
        when(productoRepository.existsBySku("TV-001")).thenReturn(false);
        when(productoRepository.save(any(Producto.class))).thenReturn(producto);

        Producto resultado = productoService.crear(producto, 1L, 1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Smart TV 55", resultado.getNombre());
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    void crear_CuandoSkuDuplicado_DeberiaRetornarNull() {
        when(productoRepository.existsBySku("TV-001")).thenReturn(true);

        Producto resultado = productoService.crear(producto, 1L, 1L);

        assertNull(resultado);
        verify(productoRepository, never()).save(any(Producto.class));
    }

    @Test
    void crear_CuandoCategoriaNoExiste_DeberiaRetornarNull() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.empty());

        Producto resultado = productoService.crear(producto, 1L, 1L);

        assertNull(resultado);
        verify(productoRepository, never()).save(any(Producto.class));
    }

    // ===== TEST: ACTUALIZAR PRODUCTO =====
    @Test
    void actualizar_CuandoProductoExiste_DeberiaActualizar() {
        Producto datosActualizados = new Producto();
        datosActualizados.setNombre("Smart TV 65");
        datosActualizados.setSku("TV-002");
        datosActualizados.setPrecio(799990.0);
        datosActualizados.setStock(5);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any(Producto.class))).thenReturn(producto);

        Producto resultado = productoService.actualizar(1L, datosActualizados);

        assertNotNull(resultado);
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    void actualizar_CuandoProductoNoExiste_DeberiaRetornarNull() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        Producto resultado = productoService.actualizar(99L, producto);

        assertNull(resultado);
        verify(productoRepository, never()).save(any(Producto.class));
    }

    // ===== TEST: ELIMINAR PRODUCTO =====
    @Test
    void eliminar_CuandoProductoExiste_DeberiaEliminar() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        doNothing().when(productoRepository).delete(producto);

        boolean resultado = productoService.eliminar(1L);

        assertTrue(resultado);
        verify(productoRepository, times(1)).delete(producto);
    }

    @Test
    void eliminar_CuandoProductoNoExiste_DeberiaRetornarFalse() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = productoService.eliminar(99L);

        assertFalse(resultado);
        verify(productoRepository, never()).delete(any(Producto.class));
    }

    // ===== TEST: LISTAR PRODUCTOS =====
    @Test
    void listar_SinFiltros_DeberiaRetornarTodos() {
        List<Producto> productos = Arrays.asList(producto);
        when(productoRepository.findAll()).thenReturn(productos);

        List<Producto> resultado = productoService.listar(null, null, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void listar_FiltroPorNombre_DeberiaRetornarProductos() {
        List<Producto> productos = Arrays.asList(producto);
        when(productoRepository.findByNombreContaining("Smart")).thenReturn(productos);

        List<Producto> resultado = productoService.listar("Smart", null, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(productoRepository, times(1)).findByNombreContaining("Smart");
    }

    @Test
    void obtenerPorId_CuandoProductoExiste_DeberiaRetornarProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }
}