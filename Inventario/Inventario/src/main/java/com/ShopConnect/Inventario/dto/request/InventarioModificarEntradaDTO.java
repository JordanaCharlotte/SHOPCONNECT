package com.ShopConnect.Inventario.dto.request;

//Esto es un DTO de Entrada
public class InventarioModificarEntradaDTO {
    private Long productoId;
    private Integer stock;

    public InventarioModificarEntradaDTO() {}

    public InventarioModificarEntradaDTO(Long productoId, Integer stock) {
        this.productoId = productoId;
        this.stock = stock;
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
