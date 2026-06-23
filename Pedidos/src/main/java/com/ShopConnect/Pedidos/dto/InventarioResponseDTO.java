package com.ShopConnect.Pedidos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de respuesta del microservicio Inventario.")
public class InventarioResponseDTO {

    @Schema(description = "ID del inventario.", example = "1")
    private Long id;

    @Schema(description = "ID del producto.", example = "1")
    private Long productoId;

    @Schema(description = "Stock disponible.", example = "10")
    private Integer stock;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}