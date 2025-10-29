// Ubicación: src/main/java/org/example/trabajo2ces2/Trabajo2Ces2Application.java
package org.example.trabajo2ces2; // Paquete base de tu proyecto

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // Habilita la autoconfiguración de Spring Boot
public class Trabajo2Ces2Application { // Nombre de tu clase principal

    public static void main(String[] args) {
        // Ejecuta la aplicación Spring Boot usando el nombre de tu clase
        SpringApplication.run(Trabajo2Ces2Application.class, args);
        System.out.println("\n--- Aplicación Iniciada ---");
        System.out.println("Accede a los endpoints en tu navegador, por ejemplo:");
        System.out.println("http://localhost:8080/punto1");
        System.out.println("http://localhost:8080/punto2");
        System.out.println("http://localhost:8080/punto3");
        System.out.println("http://localhost:8080/punto4");
        System.out.println("http://localhost:8080/punto5");
        System.out.println("http://localhost:8080/datos"); // Para ver los datos generales
    }
}