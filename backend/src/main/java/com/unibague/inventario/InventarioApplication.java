package com.unibague.inventario;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

/**
 * Clase principal que arranca la aplicación Spring Boot. Incluye un runner
 * para precargar algunas semillas de ejemplo al iniciar la aplicación.
 */
@SpringBootApplication
public class InventarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }

    /**
     * Precarga algunos datos de ejemplo para facilitar las pruebas iniciales
     * del microservicio.
     */
    @Bean
    public CommandLineRunner dataLoader(SemillaRepository repository) {
        return args -> {
            if (!repository.existsByCodigo("S001")) {
                repository.save(new Semilla(
                        "S001", "Maíz amarillo", 1200.0, 50,
                        "Cereal", 92.5,
                        LocalDateTime.now().minusDays(5),
                        "900123456"
                ));
            }
            if (!repository.existsByCodigo("S002")) {
                repository.save(new Semilla(
                        "S002", "Frijol rojo", 1500.0, 30,
                        "Leguminosa", 85.0,
                        LocalDateTime.now().minusDays(2),
                        "900654321"
                ));
            }
        };
    }
}