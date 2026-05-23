package com.ShopConnect.Pagos.Service;

import com.ShopConnect.Pagos.Model.Pago;
import com.ShopConnect.Pagos.Model.MetodoPago;
import com.ShopConnect.Pagos.Model.TransaccionPago;
import com.ShopConnect.Pagos.Repository.PagoRepository;
import com.ShopConnect.Pagos.Repository.MetodoPagoRepository;
import com.ShopConnect.Pagos.Repository.TransaccionPagoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private MetodoPagoRepository metodoRepository;

    @Autowired
    private TransaccionPagoRepository transaccionRepository;

    public List<Pago> listar() {
        return pagoRepository.findAll();
    }

    public Pago buscarPorId(Long id) {
        return pagoRepository.findById(id).orElse(null);
    }

    public Pago crear(Pago pago, Long metodoId) {
        MetodoPago metodo = metodoRepository.findById(metodoId).orElse(null);

        if (metodo == null) {
            return null;
        }

        pago.setMetodo(metodo);
        return pagoRepository.save(pago);
    }

    public void eliminar(Long id) {
        pagoRepository.deleteById(id);
    }

    public TransaccionPago registrarTransaccion(Long pagoId, TransaccionPago transaccion) {
        Pago pago = pagoRepository.findById(pagoId).orElse(null);

        if (pago == null) {
            return null;
        }

        transaccion.setPago(pago);
        return transaccionRepository.save(transaccion);
    }

    public List<Pago> buscarPorPedido(Long pedidoId) {
        return pagoRepository.findByPedidoId(pedidoId);
    }
}