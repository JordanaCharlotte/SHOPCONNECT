package com.ShopConnect.Pedidos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de respuesta del microservicio Productos.")
public class ProductoResponseDTO {

    @Schema(description = "ID del producto.", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto.", example = "TV Samsung 55 pulgadas")
    private String nombre;

    @Schema(description = "Precio del producto.", example = "699990")
    private Double precio;

    @Schema(description = "Stock disponible.", example = "10")
    private Integer stock;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}