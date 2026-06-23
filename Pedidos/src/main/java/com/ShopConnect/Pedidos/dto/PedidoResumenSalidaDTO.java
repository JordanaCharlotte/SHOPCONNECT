package com.ShopConnect.Pedidos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "DTO de salida para resumen de pedido.")
public class PedidoResumenSalidaDTO {

    @Schema(description = "ID del pedido.", example = "1")
    private Long id;

    @Schema(description = "ID del usuario.", example = "1")
    private Long usuarioId;

    @Schema(description = "Fecha del pedido.", example = "2026-06-21T10:30:00")
    private LocalDateTime fechaPedido;

    @Schema(description = "Total del pedido.", example = "15000.0")
    private Double total;

    @Schema(description = "Estado del pedido.", example = "PENDIENTE")
    private String estado;

    @Schema(description = "Dirección de envío.", example = "Calle Falsa 123, Santiago")
    private String direccionEnvio;

    @Schema(description = "Método de envío.", example = "Retiro en tienda")
    private String metodoEnvio;

    public PedidoResumenSalidaDTO() {}

    public PedidoResumenSalidaDTO(Long id, Long usuarioId, LocalDateTime fechaPedido, Double total, String estado, String direccionEnvio, String metodoEnvio) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fechaPedido = fechaPedido;
        this.total = total;
        this.estado = estado;
        this.direccionEnvio = direccionEnvio;
        this.metodoEnvio = metodoEnvio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public String getMetodoEnvio() { return metodoEnvio; }
    public void setMetodoEnvio(String metodoEnvio) { this.metodoEnvio = metodoEnvio; }
}