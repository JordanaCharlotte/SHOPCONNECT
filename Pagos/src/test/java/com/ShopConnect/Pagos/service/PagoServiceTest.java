package com.ShopConnect.Pagos.service;

import com.ShopConnect.Pagos.model.MetodoPago;
import com.ShopConnect.Pagos.model.Pago;
import com.ShopConnect.Pagos.model.TransaccionPago;
import com.ShopConnect.Pagos.repository.MetodoPagoRepository;
import com.ShopConnect.Pagos.repository.PagoRepository;
import com.ShopConnect.Pagos.repository.TransaccionPagoRepository;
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
class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    @Mock
    private MetodoPagoRepository metodoRepository;

    @Mock
    private TransaccionPagoRepository transaccionRepository;

    @InjectMocks
    private PagoService pagoService;

    private Pago pago;
    private MetodoPago metodo;
    private TransaccionPago transaccion;

    @BeforeEach
    void setUp() {
        metodo = new MetodoPago();
        metodo.setId(1L);
        metodo.setNombre("TARJETA");
        metodo.setActivo(true);

        pago = new Pago();
        pago.setId(1L);
        pago.setMonto(15000.0);
        pago.setPedidoId(100L);
        pago.setMetodo(metodo);

        transaccion = new TransaccionPago();
        transaccion.setId(1L);
        transaccion.setCodigoRef("TRX-001");
        transaccion.setDetalle("Pago exitoso");
        transaccion.setPago(pago);
    }

    // ===== TEST: CREAR PAGO =====
    @Test
    void crear_CuandoMetodoExiste_DeberiaCrearPago() {
        when(metodoRepository.findById(1L)).thenReturn(Optional.of(metodo));
        when(pagoRepository.save(any(Pago.class))).thenReturn(pago);

        Pago resultado = pagoService.crear(pago, 1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(15000.0, resultado.getMonto());
        assertEquals("TARJETA", resultado.getMetodo().getNombre());
        verify(pagoRepository, times(1)).save(any(Pago.class));
    }

    @Test
    void crear_CuandoMetodoNoExiste_DeberiaRetornarNull() {
        when(metodoRepository.findById(1L)).thenReturn(Optional.empty());

        Pago resultado = pagoService.crear(pago, 1L);

        assertNull(resultado);
        verify(pagoRepository, never()).save(any(Pago.class));
    }

    // ===== TEST: BUSCAR PAGO =====
    @Test
    void buscarPorId_CuandoExiste_DeberiaRetornarPago() {
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(pago));

        Pago resultado = pagoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void buscarPorId_CuandoNoExiste_DeberiaRetornarNull() {
        when(pagoRepository.findById(99L)).thenReturn(Optional.empty());

        Pago resultado = pagoService.buscarPorId(99L);

        assertNull(resultado);
    }

    // ===== TEST: LISTAR PAGOS =====
    @Test
    void listar_DeberiaRetornarTodosLosPagos() {
        List<Pago> pagos = Arrays.asList(pago);
        when(pagoRepository.findAll()).thenReturn(pagos);

        List<Pago> resultado = pagoService.listar();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pagoRepository, times(1)).findAll();
    }

    // ===== TEST: BUSCAR POR PEDIDO =====
    @Test
    void buscarPorPedido_CuandoExisten_DeberiaRetornarPagos() {
        List<Pago> pagos = Arrays.asList(pago);
        when(pagoRepository.findByPedidoId(100L)).thenReturn(pagos);

        List<Pago> resultado = pagoService.buscarPorPedido(100L);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pagoRepository, times(1)).findByPedidoId(100L);
    }

    @Test
    void buscarPorPedido_CuandoNoExisten_DeberiaRetornarListaVacia() {
        when(pagoRepository.findByPedidoId(999L)).thenReturn(Arrays.asList());

        List<Pago> resultado = pagoService.buscarPorPedido(999L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(pagoRepository, times(1)).findByPedidoId(999L);
    }

    // ===== TEST: REGISTRAR TRANSACCIÓN =====
    @Test
    void registrarTransaccion_CuandoPagoExiste_DeberiaRegistrar() {
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(pago));
        when(transaccionRepository.save(any(TransaccionPago.class))).thenReturn(transaccion);

        TransaccionPago resultado = pagoService.registrarTransaccion(1L, transaccion);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("TRX-001", resultado.getCodigoRef());
        verify(transaccionRepository, times(1)).save(any(TransaccionPago.class));
    }

    @Test
    void registrarTransaccion_CuandoPagoNoExiste_DeberiaRetornarNull() {
        when(pagoRepository.findById(99L)).thenReturn(Optional.empty());

        TransaccionPago resultado = pagoService.registrarTransaccion(99L, transaccion);

        assertNull(resultado);
        verify(transaccionRepository, never()).save(any(TransaccionPago.class));
    }

    // ===== TEST: ELIMINAR PAGO =====
    @Test
    void eliminar_DeberiaEliminarPago() {
        doNothing().when(pagoRepository).deleteById(1L);

        pagoService.eliminar(1L);

        verify(pagoRepository, times(1)).deleteById(1L);
    }
}