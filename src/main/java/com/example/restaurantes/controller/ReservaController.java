package com.example.restaurantes.controller;

import com.example.restaurantes.entity.Reserva;
import com.example.restaurantes.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Indicamos que se trata de un controlador REST
@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    // Constructor para recibir el servicio
    public ReservaController(ReservaService service) {
        this.service = service;
    }
    // POST: realizar una nueva reserva
    @PostMapping
    public ResponseEntity<?> hacerReserva(
            @RequestParam Long usuarioId,
            @RequestParam Long restauranteId,
            @RequestParam int numComensales) {

        try {

            // Creamos la reserva mediante el servicio
            Reserva reserva = service.hacerReserva(
                    usuarioId,
                    restauranteId,
                    numComensales);

            // Devolvemos la reserva creada
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(reserva);

        } catch (IllegalArgumentException e) {

            // Devolvemos un error si no se puede reservar
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // PUT: desactivar las reservas de un usuario
    @PutMapping("/dejar/{usuarioId}")
    public ResponseEntity<?> dejarReserva(
            @PathVariable Long usuarioId) {

        try {

            // Desactivamos las reservas del usuario
            service.dejarReserva(usuarioId);

            return ResponseEntity.ok(
                    "Reservas activas desactivadas correctamente");

        } catch (IllegalArgumentException e) {

            // Devolvemos el mensaje de error
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}