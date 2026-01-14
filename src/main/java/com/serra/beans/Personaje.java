package com.serra.beans;

import java.util.ArrayList;

public class Personaje {

    private int idPersonaje;
    private String nombre;
    private String especie;
    private String rol;
    private Reino reino;
    private ArrayList<Poder> poderes;

    public Personaje() {}

    public Personaje(int idPersonaje, String nombre, String especie, String rol, Reino reino) {
        this.idPersonaje = idPersonaje;
        this.nombre = nombre;
        this.especie = especie;
        this.rol = rol;
        this.reino = reino;
        this.poderes = new ArrayList<>();
    }

    public Personaje(int idPersonaje, String nombre, String especie, String rol, Reino reino, ArrayList<Poder> poderes) {
        this.idPersonaje = idPersonaje;
        this.nombre = nombre;
        this.especie = especie;
        this.rol = rol;
        this.reino = reino;
        this.poderes = poderes;
    }

    public int getIdPersonaje() {
        return idPersonaje;
    }

    public void setIdPersonaje(int idPersonaje) {
        this.idPersonaje = idPersonaje;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Reino getReino() {
        return reino;
    }

    public void setReino(Reino reino) {
        this.reino = reino;
    }

    public ArrayList<Poder> getPoderes() {
        return this.poderes;
    }

    public void setPoderes(ArrayList<Poder> poderes) {
        this.poderes=poderes;
    }

    @Override
    public String toString() {
        String poderes = "[ ";
        for (Poder poder : this.poderes) {
            poderes+=poder.getNombre() + " ";
        }
        poderes += "]";

        return "Personaje{" +
                "idPersonaje=" + idPersonaje +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", rol='" + rol + '\'' +
                ", reino=" + reino +
                ", poderes=" + poderes +
                '}';
    }
}