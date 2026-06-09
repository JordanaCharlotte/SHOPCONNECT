package com.ShopConnect.Productos.dto.request;
//Esto es un DTO de Entrada 
public class ProductoCrearEntradaDTO {
    private String nombre;
    private Double precio;
    private String descripcion;

    public ProductoCrearEntradaDTO() {}

    public ProductoCrearEntradaDTO(String nombre, Double precio, String descripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
