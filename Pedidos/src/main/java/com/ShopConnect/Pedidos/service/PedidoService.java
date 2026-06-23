package com.ShopConnect.Pedidos.service;

import com.ShopConnect.Pedidos.dto.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.dto.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.model.Pedido;
import com.ShopConnect.Pedidos.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

// Marca la clase como componente de negocio para que Spring pueda inyectarla.
@Service
public class PedidoService {

    // Logger para registrar eventos del servicio.
    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    // Repositorio JPA usado para acceder a la tabla PEDIDOS.
    private final PedidoRepository pedidoRepository;

    // Inyeccion por constructor del repositorio.
    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // Crea un nuevo pedido a partir de un DTO.
    @Transactional
    public Pedido crear(PedidoCrearEntradaDTO dto) {
        log.info("[PedidoService] Creando pedido para usuario: {}", dto.getUsuarioId());
        Pedido pedido = new Pedido();
        pedido.setUsuarioId(dto.getUsuarioId());
        pedido.setTotal(dto.getTotal());
        return pedidoRepository.save(pedido);
    }

    // Lista todos los pedidos registrados.
    public List<Pedido> listar() {
        log.info("[PedidoService] Listando pedidos");
        return pedidoRepository.findAll();
    }

    // Busca un pedido por su identificador y lo convierte a DTO.
    public PedidoResumenSalidaDTO buscarPorIdDTO(Long id) {
        log.info("[PedidoService] Buscando pedido por ID: {}", id);
        return pedidoRepository.findById(id)
                .map(this::convertirAResumenDTO)
                .orElse(null);
    }

    // Busca todos los pedidos de un usuario.
    public List<Pedido> buscarPorUsuario(Long usuarioId) {
        log.info("[PedidoService] Buscando pedidos por usuario: {}", usuarioId);
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    // Actualiza el estado de un pedido.
    @Transactional
    public Pedido actualizarEstado(Long id, Long estadoId) {
        log.info("[PedidoService] Actualizando estado del pedido: {}", id);
        return pedidoRepository.findById(id).orElse(null);
    }

    // Elimina un pedido por su identificador.
    @Transactional
    public void eliminar(Long id) {
        log.info("[PedidoService] Eliminando pedido ID: {}", id);
        pedidoRepository.deleteById(id);
    }

    // Convierte una entidad Pedido en DTO de resumen.
    private PedidoResumenSalidaDTO convertirAResumenDTO(Pedido pedido) {
        PedidoResumenSalidaDTO dto = new PedidoResumenSalidaDTO();
        dto.setId(pedido.getId());
        dto.setUsuarioId(pedido.getUsuarioId());
        dto.setTotal(pedido.getTotal());
        dto.setEstado("PENDIENTE");
        return dto;
    }
}