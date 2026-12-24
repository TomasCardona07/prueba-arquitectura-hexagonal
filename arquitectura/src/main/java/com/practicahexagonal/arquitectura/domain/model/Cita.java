package com.practicahexagonal.arquitectura.domain.model;

import java.math.BigDecimal;

public class Cita {
    private Long id;
    private String nombreCliente;
    private String servicio;
    private BigDecimal precio;

    public void validar(){
        if (nombreCliente == null || nombreCliente.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (precio.compareTo(BigDecimal.ZERO) < 0 || precio == null) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
    }

    public Cita(long id, String nombreCliente, String servicio, BigDecimal precio){
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.servicio = servicio;
        this.precio = precio;
    }

    public Cita(){

    }

    public Long getId(){
        return this.id;
    }

    public String getNombreCliente(){
        return this.nombreCliente;
    }

    public String getServicio(){
        return this.servicio;
    }

    public BigDecimal getPrecio(){
        return this.precio;
    }

    public void setId(Long nuevoId){
        this.id = nuevoId;
    }

    public void setNombreCliente(String nuevoNombre){
        this.nombreCliente = nuevoNombre;
    }

    public void setPrecio(BigDecimal nuevoPrecio){
        this.precio = nuevoPrecio;
    }

    public void setServicio(String nuevoServicio){
        this.servicio = nuevoServicio;
    }
}