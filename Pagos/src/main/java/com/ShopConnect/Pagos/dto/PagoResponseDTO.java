package com.ShopConnect.Pagos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de salida para un pago.")
public class PagoResponseDTO {

    @Schema(description = "ID del pago.", example = "1")
    private Long id;

    @Schema(description = "ID del pedido.", example = "1")
    private Long pedidoId;

    @Schema(description = "Monto del pago.", example = "15000.0")
    private Double monto;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}