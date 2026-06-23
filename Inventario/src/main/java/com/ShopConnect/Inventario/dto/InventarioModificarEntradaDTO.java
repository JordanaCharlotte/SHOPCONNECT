package com.ShopConnect.Inventario.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "DTO para modificar el stock de un producto.")
public class InventarioModificarEntradaDTO {

    @NotNull(message = "El ID del producto es obligatorio")
    @Schema(description = "Identificador del producto.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productoId;

    @Positive(message = "El stock debe ser mayor a cero")
    @Schema(description = "Nueva cantidad de stock.", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @Schema(description = "Tipo de movimiento: ENTRADA, SALIDA, AJUSTE.", example = "ENTRADA", requiredMode = Schema.RequiredMode.REQUIRED)
    private String tipoMovimiento;

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }

    public Integer getCantidad() { return stock; }
}