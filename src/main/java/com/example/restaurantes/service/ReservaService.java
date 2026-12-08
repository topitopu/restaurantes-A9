package com.example.restaurantes.service;

import com.example.restaurantes.entity.Reserva;
import com.example.restaurantes.entity.Restaurante;
import com.example.restaurantes.entity.Usuario;
import com.example.restaurantes.repository.ReservaRepository;
import com.example.restaurantes.repository.RestauranteRepository;
import com.example.restaurantes.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final RestauranteRepository restauranteRepository;
    private final UsuarioRepository usuarioRepository;

    // Constructor para recibir los tres repositorios
    public ReservaService(
            ReservaRepository reservaRepository,
            RestauranteRepository restauranteRepository,
            UsuarioRepository usuarioRepository) {

        this.reservaRepository = reservaRepository;
        this.restauranteRepository = restauranteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Crear una nueva reserva
    @Transactional
    public Reserva hacerReserva(Long usuarioId,
                                Long restauranteId,
                                int numComensales) {

        // Buscamos el usuario
        Usuario usuario = usuarioRepository
                .findById(usuarioId).orElse(null);

        // Buscamos el restaurante
        Restaurante restaurante = restauranteRepository
                .findById(restauranteId).orElse(null);

        // Comprobamos que ambos existen
        if (usuario == null || restaurante == null) {
            throw new IllegalArgumentException(
                    "El usuario o el restaurante no existe");
        }

        // Comprobamos que el número de comensales es válido
        if (numComensales <= 0) {
            throw new IllegalArgumentException(
                    "El numero de comensales debe ser mayor que cero");
        }

        // Calculamos las plazas disponibles
        int disponibles = restaurante.getCapacidad()
                - restaurante.getComensalesActuales();

        // Comprobamos si hay capacidad suficiente
        if (numComensales > disponibles) {
            throw new IllegalArgumentException(
                    "No hay plazas suficientes en el restaurante");
        }

        // Actualizamos los comensales actuales
        restaurante.setComensalesActuales(
                restaurante.getComensalesActuales()
                        + numComensales);

        restauranteRepository.save(restaurante);

        // Creamos la nueva reserva
        Reserva reserva = new Reserva();

        reserva.setUsuario(usuario);
        reserva.setRestaurante(restaurante);
        reserva.setNumComensales(numComensales);
        reserva.setActiva(true);

        // Guardamos la reserva
        return reservaRepository.save(reserva);
    }

    // Desactivar las reservas de un usuario
    @Transactional
    public void dejarReserva(Long usuarioId) {

        // Comprobamos que el usuario existe
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new IllegalArgumentException(
                    "El usuario no existe");
        }

        // Buscamos todas sus reservas activas
        List<Reserva> reservas = reservaRepository
                .findByUsuarioIdAndActivaTrue(usuarioId);

        // Recorremos las reservas activas
        for (Reserva reserva : reservas) {

            Restaurante restaurante = reserva.getRestaurante();

            // Restamos los comensales de la reserva
            restaurante.setComensalesActuales(
                    restaurante.getComensalesActuales()
                            - reserva.getNumComensales());

            // Guardamos la ocupación actualizada
            restauranteRepository.save(restaurante);

            // Desactivamos la reserva
            reserva.setActiva(false);

            reservaRepository.save(reserva);
        }
    }
}
