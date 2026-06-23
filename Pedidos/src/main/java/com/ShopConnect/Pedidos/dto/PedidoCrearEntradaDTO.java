package com.ShopConnect.Pedidos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;

@Schema(description = "DTO de entrada para crear un pedido.")
public class PedidoCrearEntradaDTO {

    @NotNull(message = "El ID del usuario es obligatorio")
    @Schema(description = "ID del usuario que crea el pedido.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long usuarioId;

    @Positive(message = "El total debe ser mayor a cero")
    @Schema(description = "Total del pedido.", example = "15000.0", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double total;

    @Schema(description = "Lista de IDs de productos.")
    private List<Long> productosIds;

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public List<Long> getProductosIds() { return productosIds; }
    public void setProductosIds(List<Long> productosIds) { this.productosIds = productosIds; }
}