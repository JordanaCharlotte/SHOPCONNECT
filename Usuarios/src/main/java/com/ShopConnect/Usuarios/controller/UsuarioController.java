package com.ShopConnect.Usuarios.controller;

import com.ShopConnect.Usuarios.model.Direccion;
import com.ShopConnect.Usuarios.model.Usuario;
import com.ShopConnect.Usuarios.service.UsuarioService;
import com.ShopConnect.Usuarios.dto.UsuarioLoginEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioRegistroEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioPerfilSalidaDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "API para gestionar usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Lista usuarios con filtros opcionales por rol o estado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de usuarios obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class)))
    })
    public List<Usuario> listar(
            @Parameter(description = "ID del rol para filtrar") @RequestParam(required = false) Long rolId,
            @Parameter(description = "Estado del usuario (activo/inactivo)") @RequestParam(required = false) Boolean activo) {
        return usuarioService.listar(rolId, activo);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario por ID", description = "Retorna un usuario específico según su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario encontrado",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class))),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content)
    })
    public Usuario obtener(@Parameter(description = "ID del usuario", required = true) @PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar usuario por email", description = "Retorna un usuario específico según su email")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario encontrado",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class))),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content)
    })
    public Usuario buscarPorEmail(@Parameter(description = "Email del usuario", required = true) @RequestParam String email) {
        return usuarioService.buscarPorEmail(email);
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar un nuevo usuario", description = "Registra un nuevo usuario en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioPerfilSalidaDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos o email ya registrado", content = @Content)
    })
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioPerfilSalidaDTO registrar(@Valid @RequestBody UsuarioRegistroEntradaDTO dto) {
        return usuarioService.registrar(dto);
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Autentica a un usuario con email y contraseña")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login exitoso",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioPerfilSalidaDTO.class))),
        @ApiResponse(responseCode = "401", description = "Credenciales incorrectas", content = @Content)
    })
    public UsuarioPerfilSalidaDTO login(@Valid @RequestBody UsuarioLoginEntradaDTO dto) {
        return usuarioService.login(dto);
    }

    @PostMapping("/{id}/direcciones")
    @Operation(summary = "Agregar dirección a un usuario", description = "Agrega una nueva dirección a un usuario existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dirección agregada exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Direccion.class))),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content)
    })
    public Direccion agregarDireccion(
            @Parameter(description = "ID del usuario", required = true) @PathVariable Long id,
            @RequestBody Direccion direccion) {
        return usuarioService.agregarDireccion(id, direccion);
    }
}