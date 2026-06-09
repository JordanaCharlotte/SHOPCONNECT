package com.ShopConnect.Pedidos.Controller;

import com.ShopConnect.Pedidos.Controller.dto.request.PedidoCrearEntradaDTO;
import com.ShopConnect.Pedidos.Controller.dto.response.PedidoResumenSalidaDTO;
import com.ShopConnect.Pedidos.Service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // Listar todos los pedidos
    @GetMapping
    public ResponseEntity<List<PedidoResumenSalidaDTO>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidosDTO());
    }

    // Crear un nuevo pedido
    @PostMapping
    public ResponseEntity<PedidoResumenSalidaDTO> crearPedido(@RequestBody PedidoCrearEntradaDTO pedidoDTO) {
        return ResponseEntity.ok(pedidoService.crearPedidoDTO(pedidoDTO));
    }

    // Obtener pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResumenSalidaDTO> obtenerPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.obtenerPedidoDTO(id));
    }
}