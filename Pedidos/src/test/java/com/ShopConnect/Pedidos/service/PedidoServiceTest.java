package com.ShopConnect.Pedidos.service;

import com.ShopConnect.Pedidos.model.DetallePedido;
import com.ShopConnect.Pedidos.model.EstadoPedido;
import com.ShopConnect.Pedidos.model.Pedido;
import com.ShopConnect.Pedidos.repository.DetallePedidoRepository;
import com.ShopConnect.Pedidos.repository.EstadoPedidoRepository;
import com.ShopConnect.Pedidos.repository.PedidoRepository;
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
class PedidoServiceTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private EstadoPedidoRepository estadoRepository;

    @Mock
    private DetallePedidoRepository detalleRepository;

    @InjectMocks
    private PedidoService pedidoService;

    private Pedido pedido;
    private EstadoPedido estado;
    private DetallePedido detalle;

    @BeforeEach
    void setUp() {
        estado = new EstadoPedido();
        estado.setId(1L);
        estado.setNombre("PENDIENTE");

        pedido = new Pedido();
        pedido.setId(1L);
        pedido.setUsuarioId(100L);
        pedido.setTotal(0.0);
        pedido.setEstado(estado);

        detalle = new DetallePedido();
        detalle.setId(1L);
        detalle.setProductoId(200L);
        detalle.setCantidad(2);
        detalle.setPrecio(15000.0);
        detalle.setPedido(pedido);
    }

    // ===== TEST: CREAR PEDIDO =====
    @Test
    void crear_CuandoEstadoExiste_DeberiaCrearPedido() {
        when(estadoRepository.findById(1L)).thenReturn(Optional.of(estado));
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(pedido);

        Pedido resultado = pedidoService.crear(pedido);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(100L, resultado.getUsuarioId());
        assertEquals("PENDIENTE", resultado.getEstado().getNombre());
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    @Test
    void crear_CuandoEstadoNoExiste_DeberiaRetornarNull() {
        when(estadoRepository.findById(1L)).thenReturn(Optional.empty());

        Pedido resultado = pedidoService.crear(pedido);

        assertNull(resultado);
        verify(pedidoRepository, never()).save(any(Pedido.class));
    }

    // ===== TEST: AGREGAR DETALLE =====
    @Test
    void agregarDetalle_CuandoPedidoExiste_DeberiaAgregarDetalle() {
        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));
        when(detalleRepository.findAll()).thenReturn(Arrays.asList(detalle));
        when(detalleRepository.save(any(DetallePedido.class))).thenReturn(detalle);
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(pedido);

        DetallePedido resultado = pedidoService.agregarDetalle(1L, detalle);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(200L, resultado.getProductoId());
        assertEquals(2, resultado.getCantidad());
        assertEquals(15000.0, resultado.getPrecio());
        verify(detalleRepository, times(1)).save(any(DetallePedido.class));
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    @Test
    void agregarDetalle_CuandoPedidoNoExiste_DeberiaRetornarNull() {
        when(pedidoRepository.findById(99L)).thenReturn(Optional.empty());

        DetallePedido resultado = pedidoService.agregarDetalle(99L, detalle);

        assertNull(resultado);
        verify(detalleRepository, never()).save(any(DetallePedido.class));
        verify(pedidoRepository, never()).save(any(Pedido.class));
    }

    // ===== TEST: CAMBIAR ESTADO =====
    @Test
    void cambiarEstado_CuandoPedidoYEstadoExisten_DeberiaCambiarEstado() {
        EstadoPedido nuevoEstado = new EstadoPedido();
        nuevoEstado.setId(2L);
        nuevoEstado.setNombre("CONFIRMADO");

        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));
        when(estadoRepository.findById(2L)).thenReturn(Optional.of(nuevoEstado));
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(pedido);

        Pedido resultado = pedidoService.cambiarEstado(1L, 2L);

        assertNotNull(resultado);
        assertEquals("CONFIRMADO", resultado.getEstado().getNombre());
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    @Test
    void cambiarEstado_CuandoPedidoNoExiste_DeberiaRetornarNull() {
        when(pedidoRepository.findById(99L)).thenReturn(Optional.empty());

        Pedido resultado = pedidoService.cambiarEstado(99L, 2L);

        assertNull(resultado);
        verify(pedidoRepository, never()).save(any(Pedido.class));
    }

    // ===== TEST: LISTAR PEDIDOS =====
    @Test
    void listar_CuandoNoHayFiltros_DeberiaRetornarTodos() {
        List<Pedido> pedidos = Arrays.asList(pedido);
        when(pedidoRepository.findAll()).thenReturn(pedidos);

        List<Pedido> resultado = pedidoService.listar(null, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pedidoRepository, times(1)).findAll();
    }

    @Test
    void listar_CuandoFiltroPorUsuario_DeberiaRetornarPedidosDelUsuario() {
        List<Pedido> pedidos = Arrays.asList(pedido);
        when(pedidoRepository.findByUsuarioId(100L)).thenReturn(pedidos);

        List<Pedido> resultado = pedidoService.listar(100L, null);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pedidoRepository, times(1)).findByUsuarioId(100L);
    }

    @Test
    void listar_CuandoFiltroPorEstado_DeberiaRetornarPedidosDelEstado() {
        List<Pedido> pedidos = Arrays.asList(pedido);
        when(pedidoRepository.findByEstadoId(1L)).thenReturn(pedidos);

        List<Pedido> resultado = pedidoService.listar(null, 1L);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pedidoRepository, times(1)).findByEstadoId(1L);
    }
}