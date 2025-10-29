package org.example.trabajo2ces2.models;

import java.util.Stack;
import java.util.function.Function;

public class Videojuego {
    private String nombre;
    private Genero genero;
    private Plataforma plataforma;
    private Stack<Integer> ventasMensuales;

    public Videojuego() {
        this.ventasMensuales = new Stack<>();
    }

    public Videojuego(String nombre, Genero genero, Plataforma plataforma) {
        this.nombre = nombre;
        this.genero = genero;
        this.plataforma = plataforma;
        this.ventasMensuales = new Stack<>();
    }

    // --- Getters y Setters ---
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }
    public Plataforma getPlataforma() { return plataforma; }
    public void setPlataforma(Plataforma plataforma) { this.plataforma = plataforma; }
    public Stack<Integer> getVentasMensuales() { return ventasMensuales; }

    // --- Lógica ---
    public void agregarVentaMensual(int ventas) {
        this.ventasMensuales.push(ventas);
    }

    // Método para Punto 5: Calcula y devuelve el total
    public int calcularTotalVentas(Function<Videojuego, Integer> sumarVentasFunc) {
        return sumarVentasFunc.apply(this);
    }

    // Método toString (opcional, útil para depuración)
    @Override
    public String toString() {
        return "Videojuego [Nombre=" + nombre + ", Género=" + genero + ", Plataforma=" + plataforma + "]";
    }
}
