package com.serra.beans;

public class Enemigo {

    private int idEnemigo;
    private String nombre;
    private String tipo;
    private Reino reino;

    public Enemigo() {}

    public Enemigo(int idEnemigo, String nombre, String tipo, Reino reino) {
        this.idEnemigo = idEnemigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.reino = reino;
    }

    public int getIdEnemigo() {
        return idEnemigo;
    }

    public void setIdEnemigo(int idEnemigo) {
        this.idEnemigo = idEnemigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Reino getReino() {
        return reino;
    }

    public void setReino(Reino reino) {
        this.reino = reino;
    }

    @Override
    public String toString() {
        return "Enemigo{" +
                "idEnemigo=" + idEnemigo +
                ", nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", reino=" + reino +
                '}';
    }
}

