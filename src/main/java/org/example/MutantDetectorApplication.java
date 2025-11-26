package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MutantDetectorApplication {

    public static void main(String[] args) {
        System.out.println("Iniciando la aplicación de Magneto...");
        SpringApplication.run(MutantDetectorApplication.class, args);
        System.out.println("¡Aplicación lista! Accede a: http://localhost:8080/swagger-ui.html");
    }
}