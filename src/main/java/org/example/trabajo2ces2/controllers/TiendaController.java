package org.example.trabajo2ces2.controllers;

 // Importa todas las clases del paquete models
import jakarta.annotation.PostConstruct; // Para inicializar datos
import org.example.trabajo2ces2.models.Desarrollador;
import org.example.trabajo2ces2.models.Genero;
import org.example.trabajo2ces2.models.Plataforma;
import org.example.trabajo2ces2.models.Videojuego;
import org.example.trabajo2ces2.repositories.DatosTiendaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller // Cambiado
public class TiendaController {

    // Función para sumar ventas
    private Function<Videojuego, Integer> sumarVentas = videojuego ->
            videojuego.getVentasMensuales().stream()
                    .mapToInt(Integer::intValue)
                    .sum();

    // --- PUNTO 1 ---
    // La inicialización es estática en DatosTiendaRepository
    // Creamos un endpoint para mostrar los datos iniciales
    @GetMapping("/punto1")
    public String mostrarDatosIniciales(Model model) {
        model.addAttribute("titulo", "Punto 1: Datos Iniciales (Desde Repositorio)");
        model.addAttribute("desarrollador", DatosTiendaRepository.getDesarrolladorPrincipal());
        model.addAttribute("juegosStack", DatosTiendaRepository.getStackVideojuegosEstrategiaPC());
        model.addAttribute("juegosDequeDev", DatosTiendaRepository.getDesarrolladorPrincipal().getVideojuegosDesarrollados());
        return "resultadoPunto1"; // Busca /resources/templates/resultadoPunto1.html
    }

    // --- PUNTO 2: Iteradores ---
    @GetMapping("/punto2")
    public String ejecutarPunto2(Model model) {
        Stack<Videojuego> videojuegosStack = DatosTiendaRepository.getStackVideojuegosEstrategiaPC();
        Desarrollador desarrollador = DatosTiendaRepository.getDesarrolladorPrincipal();

        // Convertimos a List para Thymeleaf (Stack y Deque son más difíciles de iterar directamente en la vista)
        List<Videojuego> listaDesdeStack = new ArrayList<>(videojuegosStack);
        List<Videojuego> listaDesdeDeque = new ArrayList<>(desarrollador.getVideojuegosDesarrollados());

        model.addAttribute("titulo", "Punto 2: Iteración de Colecciones");
        model.addAttribute("juegosStack", listaDesdeStack);
        model.addAttribute("juegosDequeDev", listaDesdeDeque);
        return "resultadoPunto2"; // Busca /resources/templates/resultadoPunto2.html
    }

    // --- PUNTO 3: Programación Funcional (Filtro) ---
    @GetMapping("/punto3")
    public String ejecutarPunto3(Model model) {
        Deque<Videojuego> dequeVideojuegos = DatosTiendaRepository.getDequeTodosVideojuegos();

        List<Videojuego> juegosPlaystation = dequeVideojuegos.stream()
                .filter(juego -> juego.getPlataforma() == Plataforma.PLAYSTATION)
                .collect(Collectors.toList());

        model.addAttribute("titulo", "Punto 3: Filtro Funcional (Juegos de PlayStation)");
        model.addAttribute("juegosFiltrados", juegosPlaystation);
        return "resultadoPunto3"; // Busca /resources/templates/resultadoPunto3.html
    }

    // --- PUNTO 4: Interface Function ---
    @GetMapping("/punto4")
    public String ejecutarPunto4(Model model) {
        Optional<Videojuego> juegoOpt = DatosTiendaRepository.getVideojuegoPorNombre("Age of Empires IV");
        String resultadoCalculo = "Videojuego 'Age of Empires IV' no encontrado.";

        if (juegoOpt.isPresent()) {
            Videojuego juegoEjemplo = juegoOpt.get();
            int ventasTotales = sumarVentas.apply(juegoEjemplo);
            resultadoCalculo = "Suma de ventas (Function) para " + juegoEjemplo.getNombre() + ": " + ventasTotales;
        }

        model.addAttribute("titulo", "Punto 4: Uso de Interface Function");
        model.addAttribute("resultado", resultadoCalculo);
        return "resultadoPunto4"; // Busca /resources/templates/resultadoPunto4.html
    }

    // --- PUNTO 5: Método en Videojuego usando Function ---
    @GetMapping("/punto5")
    public String ejecutarPunto5(Model model) {
        Optional<Videojuego> juegoOpt = DatosTiendaRepository.getVideojuegoPorNombre("Civilization VI");
        String resultadoMetodo = "Videojuego 'Civilization VI' no encontrado.";

        if (juegoOpt.isPresent()) {
            Videojuego juegoEjemplo = juegoOpt.get();
            // Llamamos al método que ahora devuelve int y formateamos aquí
            int total = juegoEjemplo.calcularTotalVentas(sumarVentas);
            resultadoMetodo = "Resultado de llamar a calcularTotalVentas() en " + juegoEjemplo.getNombre() + ": " + total;
        }

        model.addAttribute("titulo", "Punto 5: Método en Videojuego con Function");
        model.addAttribute("resultado", resultadoMetodo);
        return "resultadoPunto5"; // Busca /resources/templates/resultadoPunto5.html
    }

    // Endpoint para mostrar todos los datos de forma general
    @GetMapping("/datos")
    public String verDatosGenerales(Model model) {
        model.addAttribute("titulo", "Vista General de Datos del Repositorio");
        model.addAttribute("desarrollador", DatosTiendaRepository.getDesarrolladorPrincipal());
        model.addAttribute("juegosTodos", DatosTiendaRepository.VIDEOJUEGOS_INICIALES); // Usamos la lista estática original
        return "vistaDatos"; // Busca /resources/templates/vistaDatos.html
    }
}
