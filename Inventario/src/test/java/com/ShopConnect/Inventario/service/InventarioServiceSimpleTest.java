package com.ShopConnect.Inventario.service;

import com.ShopConnect.Inventario.repository.InventarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioServiceSimpleTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioService inventarioService;

    @Test
    void eliminar_CuandoInventarioNoExiste_DeberiaLanzarExcepcion() {
        when(inventarioRepository.existePorId(99L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> inventarioService.eliminar(99L));
        verify(inventarioRepository, times(1)).existePorId(99L);
        verify(inventarioRepository, never()).eliminarPorId(anyLong());
    }

    @Test
    void eliminar_CuandoInventarioExiste_DeberiaEliminar() {
        when(inventarioRepository.existePorId(1L)).thenReturn(true);
        doNothing().when(inventarioRepository).eliminarPorId(1L);

        inventarioService.eliminar(1L);

        verify(inventarioRepository, times(1)).existePorId(1L);
        verify(inventarioRepository, times(1)).eliminarPorId(1L);
    }
}