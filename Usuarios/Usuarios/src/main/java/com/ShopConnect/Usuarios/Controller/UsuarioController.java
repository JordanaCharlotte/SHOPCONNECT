package com.ShopConnect.Usuarios.Controller;

import com.ShopConnect.Usuarios.Model.*;
import com.ShopConnect.Usuarios.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listar(
            @RequestParam(required = false) Long rolId,
            @RequestParam(required = false) Boolean activo) {

        return usuarioService.listar(rolId, activo);
    }

    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public Usuario buscarPorEmail(@RequestParam String email) {
        return usuarioService.buscarPorEmail(email);
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario,
                         @RequestParam Long rolId) {
        return usuarioService.crear(usuario, rolId);
    }

    @PostMapping("/{id}/direcciones")
    public Direccion agregarDireccion(@PathVariable Long id,
                                      @RequestBody Direccion direccion) {
        return usuarioService.agregarDireccion(id, direccion);
    }
    
}