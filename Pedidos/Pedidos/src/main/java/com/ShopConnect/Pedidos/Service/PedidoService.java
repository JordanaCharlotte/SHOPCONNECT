package com.ShopConnect.Pedidos.Service;

import com.ShopConnect.Pedidos.dto.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.dto.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.Model.Pedido;
import com.ShopConnect.Pedidos.Repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    private PedidoResumenSalidaDTO convertirADTO(Pedido pedido) {
        PedidoResumenSalidaDTO dto = new PedidoResumenSalidaDTO();
        dto.setId(pedido.getId());
        dto.setUsuarioId(pedido.getUsuarioId());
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