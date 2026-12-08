package com.example.restaurantes.controller;

import com.example.restaurantes.entity.Restaurante;
import com.example.restaurantes.service.RestauranteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador de la API REST
@RestController
@RequestMapping("/restaurantes")
public class RestauranteController {

    private final RestauranteService service;

    // Constructor para acceder al servicio
    public RestauranteController(RestauranteService service) {
        this.service = service;
    }

    // Crear un restaurante
    @PostMapping
    public ResponseEntity<Restaurante> crear(@RequestBody Restaurante restaurante) {
        return ResponseEntity.status(201)
                .body(service.crearRestaurante(restaurante));
    }

    // Listar todos los restaurantes
    @GetMapping
    public List<Restaurante> listar() {
        return service.listarRestaurantes();
    }

    // Consultar un restaurante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Restaurante> buscar(@PathVariable Long id) {

        Restaurante restaurante = service.buscarRestaurante(id);

        if (restaurante != null) {
            return ResponseEntity.ok(restaurante);
        }

        return ResponseEntity.notFound().build();
    }

    // Modificar un restaurante
    @PutMapping("/{id}")
    public ResponseEntity<?> modificar(
            @PathVariable Long id,
            @RequestBody Restaurante datos) {

        try {

            // Modificamos el restaurante
            Restaurante restaurante = service.modificarRestaurante(id, datos);

            // Si existe, devolvemos el restaurante modificado
            if (restaurante != null) {
                return ResponseEntity.ok(restaurante);
            }

            // Si no existe, devolvemos un error 404
            return ResponseEntity.notFound().build();

        } catch (IllegalArgumentException e) {

            // Devolvemos un error si la capacidad es insuficiente
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Eliminar un restaurante
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id) {

        try {

            // Comprobamos si se ha eliminado correctamente
            if (service.eliminarRestaurante(id)) {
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