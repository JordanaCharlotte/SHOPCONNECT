package com.ShopConnect.Pedidos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de respuesta del microservicio Usuarios.")
public class UsuarioResponseDTO {

    @Schema(description = "ID del usuario.", example = "1")
    private Long id;

    @Schema(description = "Nombre del usuario.", example = "Juan Perez")
    private String nombre;

    @Schema(description = "Email del usuario.", example = "juan@correo.com")
    private String email;

    @Schema(description = "Usuario activo.", example = "true")
    private Boolean activo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}