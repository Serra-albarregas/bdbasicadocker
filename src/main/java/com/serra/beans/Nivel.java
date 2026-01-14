package com.serra.beans;

public class Nivel {

    private int idNivel;
    private String nombre;
    private String dificultad;
    private Juego juego;
    private Reino reino;

    public Nivel() {}

    public Nivel(int idNivel, String nombre, String dificultad, Juego juego, Reino reino) {
        this.idNivel = idNivel;
        this.nombre = nombre;
        this.dificultad = dificultad;
        this.juego = juego;
        this.reino = reino;
    }

    public int getIdNivel() {
        return idNivel;
    }

    public void setIdNivel(int idNivel) {
        this.idNivel = idNivel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public Juego getJuego() {
        return juego;
    }

    public void setJuego(Juego juego) {
        this.juego = juego;
    }

    public Reino getReino() {
        return reino;
    }

    public void setReino(Reino reino) {
        this.reino = reino;
    }

    @Override
    public String toString() {
        return "Nivel{" +
                "idNivel=" + idNivel +
                ", nombre='" + nombre + '\'' +
                ", dificultad='" + dificultad + '\'' +
                ", juego=" + juego +
                ", reino=" + reino +
                '}';
    }
}

