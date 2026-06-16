package com.ShopConnect.Pagos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de entrada para crear un pago")
public class PagoRequestDTO {

    @Schema(description = "ID del pedido asociado", example = "1", required = true)
    private Long pedidoId;

    @Schema(description = "Monto del pago", example = "15000.50", required = true)
    private Double monto;

    @Schema(description = "Método de pago (TARJETA, TRANSFERENCIA, EFECTIVO)", example = "TARJETA", required = true)
    private String metodoPago;

    public PagoRequestDTO() {}

    public PagoRequestDTO(Long pedidoId, Double monto, String metodoPago) {
        this.pedidoId = pedidoId;
        this.monto = monto;
        this.metodoPago = metodoPago;
    }

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}