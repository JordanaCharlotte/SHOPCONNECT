package com.ShopConnect.Inventario.dto;

public class InventarioModificarEntradaDTO {
    private Long productoId;
    private Integer stock;
    private String tipoMovimiento;

    public InventarioModificarEntradaDTO() {}

    public InventarioModificarEntradaDTO(Long productoId, Integer stock, String tipoMovimiento) {
        this.productoId = productoId;
        this.stock = stock;
        this.tipoMovimiento = tipoMovimiento;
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

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    // Método getCantidad() para compatibilidad con el Service
    public Integer getCantidad() {
        return this.stock;
    }
}