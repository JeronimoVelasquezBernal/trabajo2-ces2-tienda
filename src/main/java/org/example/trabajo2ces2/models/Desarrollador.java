package org.example.trabajo2ces2.models;

import java.util.ArrayDeque;
import java.util.Deque;

public class Desarrollador {
    private String nombre;
    private Genero generoPrincipal;
    private Plataforma plataformaPrincipal;
    private Deque<Videojuego> videojuegosDesarrollados;

    public Desarrollador() {
        this.videojuegosDesarrollados = new ArrayDeque<>();
    }

    public Desarrollador(String nombre, Genero generoPrincipal, Plataforma plataformaPrincipal) {
        this.nombre = nombre;
        this.generoPrincipal = generoPrincipal;
        this.plataformaPrincipal = plataformaPrincipal;
        this.videojuegosDesarrollados = new ArrayDeque<>();
    }

    // --- Getters y Setters ---
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Genero getGeneroPrincipal() { return generoPrincipal; }
    public void setGeneroPrincipal(Genero generoPrincipal) { this.generoPrincipal = generoPrincipal; }
    public Plataforma getPlataformaPrincipal() { return plataformaPrincipal; }
    public void setPlataformaPrincipal(Plataforma plataformaPrincipal) { this.plataformaPrincipal = plataformaPrincipal; }
    public Deque<Videojuego> getVideojuegosDesarrollados() { return videojuegosDesarrollados; }

    // --- Lógica ---
    public void agregarVideojuego(Videojuego juego) {
        this.videojuegosDesarrollados.add(juego);
    }
    public void agregarColeccionVideojuegos(Iterable<Videojuego> juegos) {
        juegos.forEach(this.videojuegosDesarrollados::add);
    }

    @Override
    public String toString() {
        return "Desarrollador [Nombre=" + nombre + ", Género=" + generoPrincipal + ", Plataforma=" + plataformaPrincipal + "]";
    }
}