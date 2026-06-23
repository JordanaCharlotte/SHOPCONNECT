package com.ShopConnect.Pagos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "DTO de entrada para crear un pago.")
public class PagoRequestDTO {

    @NotNull(message = "El ID del pedido es obligatorio")
    @Schema(description = "Identificador del pedido.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long pedidoId;

    @NotNull(message = "El ID del metodo de pago es obligatorio")
    @Schema(description = "Identificador del metodo de pago.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long metodoId;

    @Positive(message = "El monto debe ser mayor a cero")
    @Schema(description = "Monto del pago.", example = "15000.0", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double monto;

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }

    public Long getMetodoId() { return metodoId; }
    public void setMetodoId(Long metodoId) { this.metodoId = metodoId; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}