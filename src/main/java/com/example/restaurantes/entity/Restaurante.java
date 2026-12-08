package com.example.restaurantes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurantes")
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private int capacidad;

    @Column(name = "tipo_comida")
    private String tipoComida;

    // Nuevo campo para guardar los comensales actuales
    @Column(name = "comensales_actuales")
    private int comensalesActuales = 0;

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public int getComensalesActuales() {
        return comensalesActuales;
    }

    public void setComensalesActuales(int comensalesActuales) {
        this.comensalesActuales = comensalesActuales;
    }
}
