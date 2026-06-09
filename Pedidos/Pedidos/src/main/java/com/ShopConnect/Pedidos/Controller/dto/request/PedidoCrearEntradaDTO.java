package com.ShopConnect.Pedidos.Controller.dto.request;
import java.math.BigDecimal;
import java.util.List;

public class PedidoCrearEntradaDTO {
    private Long usuarioId;
    private List<ItemProductoDTO> productos;
    private String direccionEnvio;
    private String metodoEnvio;
    
    public static class ItemProductoDTO {
        private Long productoId;
        private Integer cantidad;
        private BigDecimal precioUnitario;
        
        public ItemProductoDTO() {}
        
        public Long getProductoId() { return productoId; }
        public void setProductoId(Long productoId) { this.productoId = productoId; }
        
        public Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
        
        public BigDecimal getPrecioUnitario() { return precioUnitario; }
        public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
    }
    
    public PedidoCrearEntradaDTO() {}
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    
    public List<ItemProductoDTO> getProductos() { return productos; }
    public void setProductos(List<ItemProductoDTO> productos) { this.productos = productos; }
    
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
    
    public String getMetodoEnvio() { return metodoEnvio; }
    public void setMetodoEnvio(String metodoEnvio) { this.metodoEnvio = metodoEnvio; }
}