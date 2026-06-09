package com.ShopConnect.Pedidos.Controller.dto.response;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoResumenSalidaDTO {
    private Long id;
    private Long usuarioId;
    private LocalDateTime fechaPedido;
    private BigDecimal total;
    private String estado;
    private String direccionEnvio;
    private String metodoEnvio;
    
    public PedidoResumenSalidaDTO() {}
    
    public PedidoResumenSalidaDTO(Long id, Long usuarioId, LocalDateTime fechaPedido, BigDecimal total, String estado, String direccionEnvio, String metodoEnvio) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fechaPedido = fechaPedido;
        this.total = total;
        this.estado = estado;
        this.direccionEnvio = direccionEnvio;
        this.metodoEnvio = metodoEnvio;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    
    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }
    
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
    
    public String getMetodoEnvio() { return metodoEnvio; }
    public void setMetodoEnvio(String metodoEnvio) { this.metodoEnvio = metodoEnvio; }
}