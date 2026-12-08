package com.example.restaurantes.controller;

import com.example.restaurantes.entity.Usuario;
import com.example.restaurantes.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Indicamos que la clase es un controlador REST
@RestController

// Establecemos la ruta de la API de usuarios
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    // Constructor para recibir el servicio
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // POST: crear un usuario
    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(
            @RequestBody Usuario usuario) {

        Usuario nuevo = service.crearUsuario(usuario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevo);
    }

    // GET: listar todos los usuarios
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return service.listarUsuarios();
    }

    // GET: buscar un usuario por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuario(
            @PathVariable Long id) {

        Usuario usuario = service.buscarUsuario(id);

        // Si no existe, devolvemos un error 404
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        // Si existe, devolvemos sus datos
        return ResponseEntity.ok(usuario);
    }

    // DELETE: eliminar un usuario por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(
            @PathVariable Long id) {

        try {

            // Comprobamos si se ha eliminado correctamente
            if (service.eliminarUsuario(id)) {
                return ResponseEntity.noContent().build();
            }

            // Si no existe, devolvemos un error 404
            return ResponseEntity.notFound().build();

        } catch (IllegalArgumentException e) {

            // Devolvemos un error si tiene reservas asociadas
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}