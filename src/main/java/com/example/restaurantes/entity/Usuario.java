package com.example.restaurantes.entity;

// Importamos las anotaciones necesarias de JPA
import jakarta.persistence.*;

// Indicamos que la clase representa una entidad
@Entity

// Relacionamos la entidad con la tabla usuarios
@Table(name = "usuarios")
public class Usuario {

    // Identificador único del usuario
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del usuario
    private String nombre;

    // Relacionamos el atributo con la columna de la tabla
    @Column(name = "correo_electronico")
    private String correoElectronico;

    // Getters y setters

    // Obtenemos el identificador
    public Long getId() {
        return id;
    }

    // Asignamos el identificador
    public void setId(Long id) {
        this.id = id;
    }

    // Obtenemos el nombre
    public String getNombre() {
        return nombre;
    }

    // Asignamos el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtenemos el correo electrónico
    public String getCorreoElectronico() {
        return correoElectronico;
    }

    // Asignamos el correo electrónico
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
}