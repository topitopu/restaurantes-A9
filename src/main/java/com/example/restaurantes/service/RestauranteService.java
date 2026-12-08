package com.example.restaurantes.service;

import com.example.restaurantes.entity.Restaurante;
import com.example.restaurantes.repository.RestauranteRepository;
import com.example.restaurantes.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// Indicamos que la clase contiene la lógica de negocio
@Service
public class RestauranteService {

    private final RestauranteRepository repository;
    private final ReservaRepository reservaRepository;

    // Constructor para recibir los repositorios
    public RestauranteService(RestauranteRepository repository,
                              ReservaRepository reservaRepository) {

        this.repository = repository;
        this.reservaRepository = reservaRepository;
    }

    // Crear un nuevo restaurante
    public Restaurante crearRestaurante(Restaurante restaurante) {

        // Inicializamos los comensales actuales a cero
        restaurante.setComensalesActuales(0);

        return repository.save(restaurante);
    }

    // Listar todos los restaurantes
    public List<Restaurante> listarRestaurantes() {
        return repository.findAll();
    }

    // Buscar un restaurante por su identificador
    public Restaurante buscarRestaurante(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Modificar un restaurante existente
    public Restaurante modificarRestaurante(Long id, Restaurante datos) {

        Restaurante restaurante = buscarRestaurante(id);

        if (restaurante != null) {

            // Comprobamos que la nueva capacidad es suficiente
            if (datos.getCapacidad() < restaurante.getComensalesActuales()) {
                throw new IllegalArgumentException(
                        "La capacidad no puede ser inferior a los comensales actuales");
            }

            // Solo modificamos la capacidad y el tipo de comida
            restaurante.setCapacidad(datos.getCapacidad());
            restaurante.setTipoComida(datos.getTipoComida());

            return repository.save(restaurante);
        }

        return null;
    }

    // Eliminar un restaurante
    public boolean eliminarRestaurante(Long id) {

        // Comprobamos si el restaurante existe
        if (repository.existsById(id)) {

            // Comprobamos si tiene reservas asociadas
            if (reservaRepository.existsByRestauranteId(id)) {
                throw new IllegalArgumentException(
                        "No se puede eliminar un restaurante con reservas asociadas");
            }

            // Eliminamos el restaurante
            repository.deleteById(id);
            return true;
        }

        // Si el restaurante no existe, devolvemos false
        return false;
    }
}