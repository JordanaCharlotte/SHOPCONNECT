package com.ShopConnect.Inventario.service;

import com.ShopConnect.Inventario.model.Inventario;
import com.ShopConnect.Inventario.model.MovimientoInventario;
import com.ShopConnect.Inventario.repository.InventarioRepository;
import com.ShopConnect.Inventario.repository.MovimientoInventarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @Mock
    private MovimientoInventarioRepository movimientoRepository;

    @InjectMocks
    private InventarioService inventarioService;

    private Inventario inventario;
    private MovimientoInventario movimiento;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        inventario.setId(1L);
        inventario.setProductoId(100L);
        inventario.setStock(50);
        inventario.setStockMinimo(10);

        movimiento = new MovimientoInventario();
        movimiento.setProductoId(100L);
        movimiento.setCantidad(5);
        movimiento.setTipo("ENTRADA");
    }

    // ===== TEST: CREAR INVENTARIO =====
    // Given: Un nuevo inventario para un producto que no existe
    // When: Se llama al metodo crear()
    // Then: El inventario se guarda exitosamente

    @Test
    void crear_CuandoProductoNoExiste_DeberiaGuardarInventario() {
        // Given
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.empty());
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);

        // When
        Inventario resultado = inventarioService.crear(inventario);

        // Then
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(100L, resultado.getProductoId());
        assertEquals(50, resultado.getStock());
        verify(inventarioRepository, times(1)).save(any(Inventario.class));
    }

    @Test
    void crear_CuandoProductoYaExiste_DeberiaRetornarNull() {
        // Given
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventario));

        // When
        Inventario resultado = inventarioService.crear(inventario);

        // Then
        assertNull(resultado);
        verify(inventarioRepository, never()).save(any(Inventario.class));
    }

    // ===== TEST: MOVIMIENTO DE INVENTARIO =====
    // Given: Un inventario existente con stock 50
    // When: Se registra una entrada de 5 unidades
    // Then: El stock debe aumentar a 55

    @Test
    void mover_CuandoEntrada_DeberiaAumentarStock() {
        // Given
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);
        when(movimientoRepository.save(any(MovimientoInventario.class))).thenReturn(movimiento);

        // When
        MovimientoInventario resultado = inventarioService.mover(movimiento);

        // Then
        assertNotNull(resultado);
        assertEquals(55, inventario.getStock()); // 50 + 5 = 55
        verify(inventarioRepository, times(1)).save(inventario);
        verify(movimientoRepository, times(1)).save(movimiento);
    }

    @Test
    void mover_CuandoSalidaConStockSuficiente_DeberiaDisminuirStock() {
        // Given
        movimiento.setTipo("SALIDA");
        movimiento.setCantidad(10);
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);
        when(movimientoRepository.save(any(MovimientoInventario.class))).thenReturn(movimiento);

        // When
        MovimientoInventario resultado = inventarioService.mover(movimiento);

        // Then
        assertNotNull(resultado);
        assertEquals(40, inventario.getStock()); // 50 - 10 = 40
    }

    @Test
    void mover_CuandoSalidaConStockInsuficiente_DeberiaRetornarNull() {
        // Given
        movimiento.setTipo("SALIDA");
        movimiento.setCantidad(100);
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventario));

        // When
        MovimientoInventario resultado = inventarioService.mover(movimiento);

        // Then
        assertNull(resultado);
        verify(inventarioRepository, never()).save(any(Inventario.class));
        verify(movimientoRepository, never()).save(any(MovimientoInventario.class));
    }

    @Test
    void mover_CuandoInventarioNoExiste_DeberiaRetornarNull() {
        // Given
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.empty());

        // When
        MovimientoInventario resultado = inventarioService.mover(movimiento);

        // Then
        assertNull(resultado);
        verify(inventarioRepository, never()).save(any(Inventario.class));
        verify(movimientoRepository, never()).save(any(MovimientoInventario.class));
    }

    // ===== TEST: ELIMINAR INVENTARIO =====
    // Given: Un inventario existente
    // When: Se elimina por ID
    // Then: El inventario se elimina correctamente

    @Test
    void eliminar_CuandoInventarioExiste_DeberiaEliminar() {
        // Given
        when(inventarioRepository.existePorId(1L)).thenReturn(true);
        doNothing().when(inventarioRepository).eliminarPorId(1L);

        // When
        inventarioService.eliminar(1L);

        // Then
        verify(inventarioRepository, times(1)).eliminarPorId(1L);
    }

    @Test
    void eliminar_CuandoInventarioNoExiste_DeberiaLanzarExcepcion() {
        // Given
        when(inventarioRepository.existePorId(99L)).thenReturn(false);

        // When & Then
        assertThrows(RuntimeException.class, () -> inventarioService.eliminar(99L));
        verify(inventarioRepository, never()).eliminarPorId(anyLong());
    }
}