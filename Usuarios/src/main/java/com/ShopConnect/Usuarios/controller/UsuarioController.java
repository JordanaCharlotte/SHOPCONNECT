package com.ShopConnect.Usuarios.controller;

import com.ShopConnect.Usuarios.dto.UsuarioLoginEntradaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioPerfilSalidaDTO;
import com.ShopConnect.Usuarios.dto.UsuarioRegistroEntradaDTO;
import com.ShopConnect.Usuarios.model.Usuario;
import com.ShopConnect.Usuarios.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST para gestionar usuarios.
@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Operaciones CRUD para administrar usuarios.")
public class UsuarioController {

    // Servicio que contiene la logica de negocio de usuarios.
    private final UsuarioService service;

    // Inyeccion por constructor: Spring entrega una instancia de UsuarioService.
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // Endpoint POST para registrar un nuevo usuario.
    @PostMapping("/registro")
    @Operation(summary = "Registrar usuario", description = "Registra un nuevo usuario en el sistema.")
    @ApiResponse(responseCode = "200", description = "Usuario registrado correctamente.")
    @ApiResponse(responseCode = "400", description = "Datos invalidos o email duplicado.")
    public ResponseEntity<?> registrar(@Valid @RequestBody UsuarioRegistroEntradaDTO dto) {
        Usuario creado = service.registrar(dto);
        if (creado == null) return ResponseEntity.badRequest().body("Error al registrar usuario");
        return ResponseEntity.ok(creado);
    }

    // Endpoint POST para autenticar un usuario.
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesion", description = "Autentica un usuario con email y password.")
    @ApiResponse(responseCode = "200", description = "Autenticacion exitosa.")
    @ApiResponse(responseCode = "401", description = "Credenciales invalidas.")
    public ResponseEntity<?> login(@Valid @RequestBody UsuarioLoginEntradaDTO dto) {
        Usuario usuario = service.autenticar(dto.getEmail(), dto.getPassword());
        if (usuario == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales invalidas");
        return ResponseEntity.ok(usuario);
    }

    // Endpoint GET para listar todos los usuarios.
    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Retorna todos los usuarios registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente.")
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(service.listar(null, null));
    }

    // Endpoint GET para buscar un usuario por ID.
    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario por ID", description = "Busca un usuario usando su identificador.")
    @ApiResponse(responseCode = "200", description = "Usuario encontrado.")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado.")
    public ResponseEntity<UsuarioPerfilSalidaDTO> buscarPorId(@Parameter(description = "Identificador del usuario.", example = "1") @PathVariable Long id) {
        UsuarioPerfilSalidaDTO dto = service.buscarPorIdDTO(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    // Endpoint PUT para actualizar un usuario.
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar usuario", description = "Actualiza los datos de un usuario existente.")
    @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente.")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado.")
    public ResponseEntity<?> actualizar(@Parameter(description = "Identificador del usuario.", example = "1") @PathVariable Long id, @Valid @RequestBody UsuarioRegistroEntradaDTO dto) {
        Usuario actualizado = service.actualizar(id, dto);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    // Endpoint DELETE para eliminar un usuario.
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario por su identificador.")
    @ApiResponse(responseCode = "204", description = "Usuario eliminado correctamente.")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del usuario.", example = "1") @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}