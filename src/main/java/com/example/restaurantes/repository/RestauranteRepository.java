package com.example.restaurantes.repository;

import com.example.restaurantes.entity.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para acceder a la tabla de restaurantes
public interface RestauranteRepository
        extends JpaRepository<Restaurante, Long> {

}