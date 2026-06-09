package com.ShopConnect.Pedidos.Service;

import com.ShopConnect.Pedidos.Controller.dto.request.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.Controller.dto.response.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.Model.Pedido;
import com.ShopConnect.Pedidos.Model.DetallePedido;
import com.ShopConnect.Pedidos.Model.EstadoPedido;
import com.ShopConnect.Pedidos.Repository.PedidoRepository;
import com.ShopConnect.Pedidos.Repository.EstadoPedidoRepository;
import com.ShopConnect.Pedidos.Repository.DetallePedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private EstadoPedidoRepository estadoRepository;

    @Autowired
    private DetallePedidoRepository detalleRepository;

    // ========== MÉTODOS ORIGINALES ==========

    public List<Pedido> listar(Long usuarioId, Long estadoId) {
        if (usuarioId != null) {
            return pedidoRepository.findByUsuarioId(usuarioId);
        }
        if (estadoId != null) {
            return pedidoRepository.findByEstadoId(estadoId);
        }
        return pedidoRepository.findAll();
    }

    public Pedido crear(Pedido pedido) {
        EstadoPedido estado = estadoRepository.findById(1L).orElse(null);
        if (estado == null) {
            return null;
        }
        pedido.setEstado(estado);
        pedido.setTotal(0.0);
        return pedidoRepository.save(pedido);
    }

    public DetallePedido agregarDetalle(Long pedidoId, DetallePedido detalle) {
        Pedido pedido = pedidoRepository.findById(pedidoId).orElse(null);
        if (pedido == null) {
            return null;
        }
        detalle.setPedido(pedido);
        detalleRepository.save(detalle);

        List<DetallePedido> detalles = detalleRepository.findAll();
        double total = 0;
        for (DetallePedido d : detalles) {
            if (d.getPedido().getId().equals(pedidoId)) {
                total += d.getCantidad() * d.getPrecio();
            }
        }
        pedido.setTotal(total);
        pedidoRepository.save(pedido);
        return detalle;
    }

    public Pedido cambiarEstado(Long pedidoId, Long estadoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId).orElse(null);
        EstadoPedido estado = estadoRepository.findById(estadoId).orElse(null);
        if (pedido == null || estado == null) {
            return null;
        }
        pedido.setEstado(estado);
        return pedidoRepository.save(pedido);
    }

    // ========== MÉTODOS CON DTO ==========

    private PedidoResumenSalidaDTO convertirADTO(Pedido pedido) {
        PedidoResumenSalidaDTO dto = new PedidoResumenSalidaDTO();
        dto.setId(pedido.getId());
        dto.setUsuarioId(pedido.getUsuarioId());
        dto.setTotal(BigDecimal.valueOf(pedido.getTotal()));
        return dto;
    }

    public List<PedidoResumenSalidaDTO> listarPedidosDTO() {
        return pedidoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public PedidoResumenSalidaDTO obtenerPedidoDTO(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        return convertirADTO(pedido);
    }

    public PedidoResumenSalidaDTO crearPedidoDTO(PedidoCrearEntradaDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setUsuarioId(dto.getUsuarioId());
        Pedido saved = pedidoRepository.save(pedido);
        return convertirADTO(saved);
    }
}