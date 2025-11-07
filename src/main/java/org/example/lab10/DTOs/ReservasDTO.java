package org.example.lab10.DTOs;

import java.time.LocalDateTime;

public class ReservasDTO {
    private int id_item;                 // para cancelar
    private String tituloEvento;
    private LocalDateTime fechaEvento;
    private String usuarioNombres;
    private String usuarioApellidos;
    private String usuarioEmail;
    private String nombreTicket;
    private int cantidad;

    public int getId_item() {
        return id_item;
    }
    public void setId_item(int id_item) {
        this.id_item = id_item;
    }
    public String getTituloEvento() {
        return tituloEvento;
    }
    public void setTituloEvento(String tituloEvento) {
        this.tituloEvento = tituloEvento;
    }
    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }
    public void setFechaEvento(LocalDateTime fechaEvento) {
        this.fechaEvento = fechaEvento;
    }
    public String getUsuarioNombres() {
        return usuarioNombres;
    }
    public void setUsuarioNombres(String usuarioNombres) {
        this.usuarioNombres = usuarioNombres;
    }
    public String getUsuarioApellidos() {
        return usuarioApellidos;
    }
    public void setUsuarioApellidos(String usuarioApellidos) {
        this.usuarioApellidos = usuarioApellidos;
    }
    public String getUsuarioEmail() {
        return usuarioEmail;
    }
    public void setUsuarioEmail(String usuarioEmail) {
        this.usuarioEmail = usuarioEmail;
    }
    public String getNombreTicket() {
        return nombreTicket;
    }
    public void setNombreTicket(String nombreTicket) {
        this.nombreTicket = nombreTicket;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
