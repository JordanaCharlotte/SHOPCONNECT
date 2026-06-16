package com.ShopConnect.Pedidos.controller;

import com.ShopConnect.Pedidos.dto.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.dto.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<PedidoResumenSalidaDTO>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidosDTO());
    }

    @PostMapping
    public ResponseEntity<PedidoResumenSalidaDTO> crearPedido(@RequestBody PedidoCrearEntradaDTO pedidoDTO) {
        return ResponseEntity.ok(pedidoService.crearPedidoDTO(pedidoDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResumenSalidaDTO> obtenerPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.obtenerPedidoDTO(id));
    }
}