package com.ShopConnect.Productos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "DTO de entrada para crear un producto.")
public class ProductoCrearEntradaDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Schema(description = "Nombre del producto.", example = "TV Samsung 55 pulgadas", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "El SKU es obligatorio")
    @Schema(description = "Codigo SKU del producto.", example = "TV-SAM-55", requiredMode = Schema.RequiredMode.REQUIRED)
    private String sku;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    @Schema(description = "Precio del producto.", example = "699990", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @Positive(message = "El stock debe ser mayor a cero")
    @Schema(description = "Cantidad en stock.", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @NotNull(message = "El ID de la categoria es obligatorio")
    @Schema(description = "Identificador de la categoria.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long categoriaId;

    @NotNull(message = "El ID de la marca es obligatorio")
    @Schema(description = "Identificador de la marca.", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long marcaId;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public Long getMarcaId() { return marcaId; }
    public void setMarcaId(Long marcaId) { this.marcaId = marcaId; }
}