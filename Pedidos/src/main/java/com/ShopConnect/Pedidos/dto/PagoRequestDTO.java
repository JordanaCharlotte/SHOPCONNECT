package com.ShopConnect.Pedidos.dto;

public class PagoRequestDTO {
    private Long pedidoId;
    private Double monto;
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