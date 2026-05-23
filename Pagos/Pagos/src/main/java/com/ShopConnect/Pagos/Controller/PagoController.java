package com.ShopConnect.Pagos.Controller;

import com.ShopConnect.Pagos.Model.Pago;
import com.ShopConnect.Pagos.Model.TransaccionPago;
import com.ShopConnect.Pagos.Service.PagoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public List<Pago> listar() {
        return pagoService.listar();
    }

    @GetMapping("/{id}")
    public Pago obtener(@PathVariable Long id) {
        return pagoService.buscarPorId(id);
    }

    @PostMapping
    public Pago crear(@RequestBody Pago pago,
                      @RequestParam Long metodoId) {
        return pagoService.crear(pago, metodoId);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pagoService.eliminar(id);
    }

    @PostMapping("/{id}/transacciones")
    public TransaccionPago registrarTransaccion(@PathVariable Long id,
                                                @RequestBody TransaccionPago transaccion) {
        return pagoService.registrarTransaccion(id, transaccion);
    }

    @GetMapping("/pedido/{pedidoId}")
    public List<Pago> buscarPorPedido(@PathVariable Long pedidoId) {
        return pagoService.buscarPorPedido(pedidoId);
    }
    
}