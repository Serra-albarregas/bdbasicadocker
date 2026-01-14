package com.serra;

import java.util.ArrayList;
import java.util.List;

import com.serra.DB.DAOs.JuegoDAO;
import com.serra.DB.DAOs.PersonajeDAO;
import com.serra.DB.DAOs.PoderDAO;
import com.serra.DB.DAOs.ReinoDAO;
import com.serra.beans.Juego;
import com.serra.beans.Personaje;
import com.serra.beans.Poder;
import com.serra.beans.Reino;

public class Main {
    public static void main(String[] args) {
        pruebaPersonajeDAO();
    }

    public static void pruebaJuegoDAO(){
        JuegoDAO juegoDAO = new JuegoDAO();

        // Insertar
        Juego sm64 = new Juego(0, "Super Mario 64", 1996, "Nintendo 64");
        juegoDAO.insertar(sm64);
        System.out.println("Insertado: " + sm64);

        // Actualizar
        sm64.setConsola("N64");
        juegoDAO.actualizar(sm64);
        System.out.println("Actualizado: " + juegoDAO.obtenerPorId(sm64.getIdJuego()));

        // Listar todos
        System.out.println("\nTodos los juegos:");
        for (Juego j : juegoDAO.listarTodos()) {
            System.out.println(j);
        }

        // Eliminar
        juegoDAO.eliminar(sm64.getIdJuego());
        System.out.println("\nDespués de eliminar: " + juegoDAO.obtenerPorId(sm64.getIdJuego()));
    }

    public static void pruebaPersonajeDAO(){
        PersonajeDAO personajeDAO = new PersonajeDAO();
        ReinoDAO reinoDAO = new ReinoDAO();
        PoderDAO poderDAO = new PoderDAO();

        // 1. OBTENER REINO
        Reino reinoChampinon = reinoDAO.obtenerPorId(1);

        // 2. OBTENER PODERES
        Poder champinon = poderDAO.obtenerPorId(1);
        Poder fuego = poderDAO.obtenerPorId(2);
        Poder estrella = poderDAO.obtenerPorId(3);

        // 3. INSERTAR PERSONAJE CON PODERES
        ArrayList<Poder> poderesBoo = new ArrayList<>();
        poderesBoo.add(champinon);
        poderesBoo.add(fuego);

        Personaje boo = new Personaje(
                0,
                "King Boo",
                "Boo",
                "Villano",
                reinoChampinon,
                poderesBoo
        );

        System.out.println("Insertando personaje...");
        personajeDAO.insertar(boo);

        // 4. COMPROBAR EXISTENCIA
        System.out.println("¿Existe Boo con ID " + boo.getIdPersonaje() + "? "
                + personajeDAO.existe(boo.getIdPersonaje()));

        // 5. OBTENER POR ID
        System.out.println("\nObteniendo personaje por ID...");
        Personaje p = personajeDAO.obtenerPorId(boo.getIdPersonaje());
        System.out.println(p);

        // 6. LISTAR TODOS
        System.out.println("\nListado completo de personajes:");
        List<Personaje> personajes = personajeDAO.listarTodos();
        for (Personaje per : personajes) {
            System.out.println(per);
        }

        // 7. ACTUALIZAR PERSONAJE Y PODERES
        System.out.println("\nActualizando personaje...");

        ArrayList<Poder> nuevosPoderes = new ArrayList<>();
        nuevosPoderes.add(estrella);

        boo.setRol("Super Villano");
        boo.setPoderes(nuevosPoderes);

        personajeDAO.actualizar(boo);

        Personaje actualizado = personajeDAO.obtenerPorId(boo.getIdPersonaje());
        System.out.println(actualizado);

        // 8. ELIMINAR PERSONAJE
        System.out.println("\nEliminando personaje...");
        personajeDAO.eliminar(boo.getIdPersonaje());

        // 9. COMPROBAR ELIMINACIÓN
        System.out.println("¿Existe después de borrar? "
                + personajeDAO.existe(boo.getIdPersonaje()));

        System.out.println("\n✔ FIN DE PRUEBAS");
    }
}