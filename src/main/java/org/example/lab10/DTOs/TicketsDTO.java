package org.example.lab10.DTOs;

import java.time.LocalDateTime;

public class TicketsDTO {
    private int id_ticket_tipo;
    private String titulo;
    private String descripcion;
    private LocalDateTime fecha;
    private String lugar;
    private String nombre;
    private double precio;
    private int cupoDisponible;

    public int getId_ticket_tipo() {
        return id_ticket_tipo;
    }
    public void setId_ticket_tipo(int id_ticket_tipo) {
        this.id_ticket_tipo = id_ticket_tipo;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getLugar() {
        return lugar;
    }
    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getCupoDisponible() {
        return cupoDisponible;
    }
    public void setCupoDisponible(int cupoDisponible) {
        this.cupoDisponible = cupoDisponible;
    }
}
