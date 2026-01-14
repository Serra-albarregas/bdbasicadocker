package com.serra.beans;

public class Reino {

    private int idReino;
    private String nombre;
    private String descripcion;

    public Reino() {}

    public Reino(int idReino, String nombre, String descripcion) {
        this.idReino = idReino;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getIdReino() {
        return idReino;
    }

    public void setIdReino(int idReino) {
        this.idReino = idReino;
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
        return "Reino{" +
                "idReino=" + idReino +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}

