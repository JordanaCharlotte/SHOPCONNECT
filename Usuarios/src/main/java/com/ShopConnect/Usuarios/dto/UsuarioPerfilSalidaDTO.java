package com.ShopConnect.Usuarios.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para el perfil de un usuario.")
public class UsuarioPerfilSalidaDTO {

    @Schema(description = "ID del usuario.", example = "1")
    private Long id;

    @Schema(description = "Nombre del usuario.", example = "Juan Perez")
    private String nombre;

    @Schema(description = "Email del usuario.", example = "juan@correo.com")
    private String email;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}