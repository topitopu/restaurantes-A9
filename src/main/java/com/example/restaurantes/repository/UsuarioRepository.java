package com.example.restaurantes.repository;

// Importamos la entidad Usuario
import com.example.restaurantes.entity.Usuario;

// Importamos la interfaz JpaRepository
import org.springframework.data.jpa.repository.JpaRepository;

// Creamos el repositorio para acceder a la tabla de usuarios
// Indicamos la entidad y el tipo de dato de su identificador
public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {

    // JpaRepository proporciona los métodos necesarios
    // para guardar, consultar y eliminar usuarios

}