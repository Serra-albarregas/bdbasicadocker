package com.serra.beans;

public class Poder {

    private int idPoder;
    private String nombre;
    private String descripcion;

    public Poder() {}

    public Poder(int idPoder, String nombre, String descripcion) {
        this.idPoder = idPoder;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getIdPoder() {
        return idPoder;
    }

    public void setIdPoder(int idPoder) {
        this.idPoder = idPoder;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Poder{" +
                "idPoder=" + idPoder +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}

