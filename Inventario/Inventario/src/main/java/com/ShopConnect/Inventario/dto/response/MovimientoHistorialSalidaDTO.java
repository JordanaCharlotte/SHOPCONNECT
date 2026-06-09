package com.ShopConnect.Inventario.dto.response;

import java.time.LocalDateTime;

//Esto es un DTO de Salida
public class MovimientoHistorialSalidaDTO {
    private Long id;
    private String tipo;
    private Integer cantidad;
    private LocalDateTime fecha;

    public MovimientoHistorialSalidaDTO() {}

    public MovimientoHistorialSalidaDTO(Long id, String tipo, Integer cantidad, LocalDateTime fecha) {
        this.id = id;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
