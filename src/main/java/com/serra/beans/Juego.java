package com.serra.beans;

public class Juego {

    private int idJuego;
    private String titulo;
    private int anioLanzamiento;
    private String consola;

    public Juego() {}

    public Juego(int idJuego, String titulo, int anioLanzamiento, String consola) {
        this.idJuego = idJuego;
        this.titulo = titulo;
        this.anioLanzamiento = anioLanzamiento;
        this.consola = consola;
    }

    public int getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(int idJuego) {
        this.idJuego = idJuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getConsola() {
        return consola;
    }

    public void setConsola(String consola) {
        this.consola = consola;
    }

    @Override
    public String toString() {
        return "Juego{" +
                "idJuego=" + idJuego +
                ", titulo='" + titulo + '\'' +
                ", anioLanzamiento=" + anioLanzamiento +
                ", consola='" + consola + '\'' +
                '}';
    }
}

