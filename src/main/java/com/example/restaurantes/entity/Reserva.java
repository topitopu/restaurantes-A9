package com.example.restaurantes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservas")
public class Reserva {

    // Identificador único de la reserva
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Usuario que realiza la reserva
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Restaurante en el que se realiza la reserva
    @ManyToOne
    @JoinColumn(name = "restaurante_id")
    private Restaurante restaurante;

    // Indicamos si la reserva está activa
    private boolean activa = true;

    // Número de comensales de la reserva
    @Column(name = "num_comensales")
    private int numComensales;

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public int getNumComensales() {
        return numComensales;
    }

    public void setNumComensales(int numComensales) {
        this.numComensales = numComensales;
    }
}