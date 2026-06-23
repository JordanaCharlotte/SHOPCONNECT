package com.ShopConnect.Pagos.service;

import com.ShopConnect.Pagos.dto.PagoRequestDTO;
import com.ShopConnect.Pagos.dto.PagoResponseDTO;
import com.ShopConnect.Pagos.model.Pago;
import com.ShopConnect.Pagos.model.TransaccionPago;
import com.ShopConnect.Pagos.repository.PagoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

// Marca la clase como componente de negocio para que Spring pueda inyectarla.
@Service
public class PagoService {

    // Logger para registrar eventos del servicio.
    private static final Logger log = LoggerFactory.getLogger(PagoService.class);

    // Repositorio JPA usado para acceder a la tabla PAGOS.
    private final PagoRepository pagoRepository;

    // Inyeccion por constructor del repositorio.
    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    // Crea un nuevo pago a partir de un DTO.
    @Transactional
    public Pago crear(PagoRequestDTO dto) {
        log.info("[PagoService] Creando pago para pedido: {}", dto.getPedidoId());
        Pago pago = new Pago();
        pago.setPedidoId(dto.getPedidoId());
        pago.setMonto(dto.getMonto());
        return pagoRepository.save(pago);
    }

    // Lista todos los pagos registrados.
    public List<Pago> listar() {
        log.info("[PagoService] Listando pagos");
        return pagoRepository.findAll();
    }

    // Busca un pago por su identificador y lo convierte a DTO.
    public PagoResponseDTO buscarPorIdDTO(Long id) {
        log.info("[PagoService] Buscando pago por ID: {}", id);
        return pagoRepository.findById(id)
                .map(this::convertirAResponseDTO)
                .orElse(null);
    }

    // Busca todos los pagos de un pedido.
    public List<Pago> buscarPorPedido(Long pedidoId) {
        log.info("[PagoService] Buscando pagos por pedido: {}", pedidoId);
        return pagoRepository.findByPedidoId(pedidoId);
    }

    // Registra una transaccion asociada a un pago.
    @Transactional
    public TransaccionPago registrarTransaccion(TransaccionPago transaccion) {
        log.info("[PagoService] Registrando transaccion");
        return null;
    }

    // Elimina un pago por su identificador.
    @Transactional
    public void eliminar(Long id) {
        log.info("[PagoService] Eliminando pago ID: {}", id);
        pagoRepository.deleteById(id);
    }

    // Convierte una entidad Pago en DTO de respuesta.
    private PagoResponseDTO convertirAResponseDTO(Pago pago) {
        PagoResponseDTO dto = new PagoResponseDTO();
        dto.setId(pago.getId());
        dto.setPedidoId(pago.getPedidoId());
        dto.setMonto(pago.getMonto());
        return dto;
    }
}