package com.ShopConnect.Pedidos.Service;

import com.ShopConnect.Pedidos.Model.*;
import com.ShopConnect.Pedidos.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private EstadoPedidoRepository estadoRepository;

    @Autowired
    private DetallePedidoRepository detalleRepository;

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

        // estado inicial = PENDIENTE (ID = 1)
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

        // recalcular total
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
}