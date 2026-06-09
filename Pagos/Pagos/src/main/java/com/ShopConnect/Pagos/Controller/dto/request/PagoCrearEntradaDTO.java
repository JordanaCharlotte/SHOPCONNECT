package com.ShopConnect.Pagos.Controller.dto.request;

import java.math.BigDecimal;

public class PagoCrearEntradaDTO {
    private Long pedidoId;
    private BigDecimal monto;
    private String metodoPago;
    private String numeroReferencia;
    private Long usuarioId;
    
    public PagoCrearEntradaDTO() {}
    
    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    
    public String getNumeroReferencia() { return numeroReferencia; }
    public void setNumeroReferencia(String numeroReferencia) { this.numeroReferencia = numeroReferencia; }
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}