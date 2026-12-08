package com.example.restaurantes.service;

import com.example.restaurantes.entity.Usuario;
import com.example.restaurantes.repository.UsuarioRepository;
import com.example.restaurantes.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// Indicamos que la clase contiene la lógica de negocio
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final ReservaRepository reservaRepository;

    // Constructor para recibir los repositorios
    public UsuarioService(UsuarioRepository repository,
                          ReservaRepository reservaRepository) {

        this.repository = repository;
        this.reservaRepository = reservaRepository;
    }

    // Crear un nuevo usuario
    public Usuario crearUsuario(Usuario usuario) {
        return repository.save(usuario);
    }

    // Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return repository.findAll();
    }

    // Buscar un usuario por su identificador
    public Usuario buscarUsuario(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Eliminar un usuario por su identificador
    public boolean eliminarUsuario(Long id) {

        // Comprobamos si el usuario existe
        if (repository.existsById(id)) {

            // Comprobamos si tiene reservas asociadas
            if (reservaRepository.existsByUsuarioId(id)) {
                throw new IllegalArgumentException(
                        "No se puede eliminar un usuario con reservas asociadas");
            }

            // Eliminamos el usuario
            repository.deleteById(id);
            return true;
        }

        // Si el usuario no existe, devolvemos false
        return false;
    }
}