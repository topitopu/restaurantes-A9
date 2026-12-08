package com.example.restaurantes.repository;

import com.example.restaurantes.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repositorio para gestionar las reservas
public interface ReservaRepository
        extends JpaRepository<Reserva, Long> {

    // Buscamos las reservas activas de un usuario
    List<Reserva> findByUsuarioIdAndActivaTrue(Long usuarioId);

    // Comprobamos si un usuario tiene reservas asociadas
    boolean existsByUsuarioId(Long usuarioId);

    // Comprobamos si un restaurante tiene reservas asociadas
    boolean existsByRestauranteId(Long restauranteId);
}