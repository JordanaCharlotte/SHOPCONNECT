package com.ShopConnect.Pagos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de salida para la respuesta de un pago")
public class PagoResponseDTO {

    @Schema(description = "ID del pago", example = "1")
    private Long id;

    @Schema(description = "Estado del pago (EXITOSO, FALLIDO, PENDIENTE)", example = "EXITOSO")
    private String estado;

    @Schema(description = "Mensaje descriptivo del resultado", example = "Pago procesado exitosamente")
    private String mensaje;

    public PagoResponseDTO() {}

    public PagoResponseDTO(Long id, String estado, String mensaje) {
        this.id = id;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}