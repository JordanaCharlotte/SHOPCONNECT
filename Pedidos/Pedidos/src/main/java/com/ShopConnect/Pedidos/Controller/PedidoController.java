package com.ShopConnect.Pedidos.Controller;

import com.ShopConnect.Pedidos.Model.*;
import com.ShopConnect.Pedidos.Service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listar(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) Long estadoId) {

        return pedidoService.listar(usuarioId, estadoId);
    }

    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return pedidoService.crear(pedido);
    }

    @PostMapping("/{id}/detalle")
    public DetallePedido agregarDetalle(
            @PathVariable Long id,
            @RequestBody DetallePedido detalle) {

        return pedidoService.agregarDetalle(id, detalle);
    }

    @PatchMapping("/{id}/estado")
    public Pedido cambiarEstado(
            @PathVariable Long id,
            @RequestParam Long estadoId) {

        return pedidoService.cambiarEstado(id, estadoId);
    }
}