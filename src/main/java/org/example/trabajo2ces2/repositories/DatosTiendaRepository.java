package org.example.trabajo2ces2.repositories;

import org.example.trabajo2ces2.models.Desarrollador;
import org.example.trabajo2ces2.models.Genero;
import org.example.trabajo2ces2.models.Plataforma;
import org.example.trabajo2ces2.models.Videojuego;

import java.util.*;
public class DatosTiendaRepository {

    public static final List<Videojuego> VIDEOJUEGOS_INICIALES;
    public static final Desarrollador DESARROLLADOR_PRINCIPAL;

    static {
        System.out.println("--- Inicializando DatosTiendaRepository ---");
        // Crear videojuegos y añadir ventas... (igual que en la respuesta anterior)
        Videojuego juego1 = new Videojuego("Age of Empires IV", Genero.ESTRATEGIA, Plataforma.PC);
        // ... (crear juego2, juego3, juego4, juego5, juegoPS) ...
        juego1.agregarVentaMensual(5000); juego1.agregarVentaMensual(5200); juego1.agregarVentaMensual(4800); juego1.agregarVentaMensual(5500); juego1.agregarVentaMensual(5300);
        // ... (agregar ventas a los demás juegos) ...
        Videojuego juego2 = new Videojuego("StarCraft II", Genero.ESTRATEGIA, Plataforma.PC);
        Videojuego juego3 = new Videojuego("Civilization VI", Genero.ESTRATEGIA, Plataforma.PC);
        Videojuego juego4 = new Videojuego("Total War: Warhammer III", Genero.ESTRATEGIA, Plataforma.PC);
        Videojuego juego5 = new Videojuego("Crusader Kings III", Genero.ESTRATEGIA, Plataforma.PC);
        Videojuego juegoPS = new Videojuego("Horizon Forbidden West", Genero.AVENTURA, Plataforma.PLAYSTATION);
        juego2.agregarVentaMensual(3000); juego2.agregarVentaMensual(3100); juego2.agregarVentaMensual(2900); juego2.agregarVentaMensual(3200); juego2.agregarVentaMensual(3050);
        juego3.agregarVentaMensual(7000); juego3.agregarVentaMensual(7500); juego3.agregarVentaMensual(6800); juego3.agregarVentaMensual(7200); juego3.agregarVentaMensual(7100);
        juego4.agregarVentaMensual(4000); juego4.agregarVentaMensual(4100); juego4.agregarVentaMensual(3900); juego4.agregarVentaMensual(4200); juego4.agregarVentaMensual(4050);
        juego5.agregarVentaMensual(6000); juego5.agregarVentaMensual(6200); juego5.agregarVentaMensual(5800); juego5.agregarVentaMensual(6500); juego5.agregarVentaMensual(6300);
        juegoPS.agregarVentaMensual(10000); juegoPS.agregarVentaMensual(11000); juegoPS.agregarVentaMensual(9500); juegoPS.agregarVentaMensual(10500); juegoPS.agregarVentaMensual(10200);


        VIDEOJUEGOS_INICIALES = List.of(juego1, juego2, juego3, juego4, juego5, juegoPS);

        DESARROLLADOR_PRINCIPAL = new Desarrollador("Paradox Interactive", Genero.ESTRATEGIA, Plataforma.PC);
        VIDEOJUEGOS_INICIALES.stream()
                .filter(j -> j.getGenero() == Genero.ESTRATEGIA && j.getPlataforma() == Plataforma.PC)
                .forEach(DESARROLLADOR_PRINCIPAL::agregarVideojuego);
        System.out.println("--- DatosTiendaRepository Inicializado ---");
    }

    // --- Métodos estáticos --- (iguales que antes)
    public static Stack<Videojuego> getStackVideojuegosEstrategiaPC() {
        Stack<Videojuego> stack = new Stack<>();
        VIDEOJUEGOS_INICIALES.stream()
                .filter(j -> j.getGenero() == Genero.ESTRATEGIA && j.getPlataforma() == Plataforma.PC)
                .forEach(stack::push);
        return stack;
    }

    public static Deque<Videojuego> getDequeTodosVideojuegos() {
        return new ArrayDeque<>(VIDEOJUEGOS_INICIALES);
    }

    public static Desarrollador getDesarrolladorPrincipal() {
        return DESARROLLADOR_PRINCIPAL;
    }

    public static Optional<Videojuego> getVideojuegoPorNombre(String nombre) {
        return VIDEOJUEGOS_INICIALES.stream()
                .filter(j -> j.getNombre().equalsIgnoreCase(nombre))
                .findFirst();
    }
}