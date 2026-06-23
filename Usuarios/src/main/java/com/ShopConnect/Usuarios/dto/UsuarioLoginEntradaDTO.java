package com.ShopConnect.Usuarios.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "DTO para iniciar sesion.")
public class UsuarioLoginEntradaDTO {

    @NotBlank(message = "El email es obligatorio")
    @Schema(description = "Email del usuario.", example = "juan@correo.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank(message = "La contrasena es obligatoria")
    @Schema(description = "Contrasena del usuario.", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}