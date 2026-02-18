package com.electrogym.rutinas_app.config;

import com.electrogym.rutinas_app.entities.Ejercicio;
import com.electrogym.rutinas_app.repositories.EjercicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EjercicioRepository ejercicioRepository;

    @Override
    public void run(String... args) throws Exception {
        if (ejercicioRepository.count() == 0) {

            Ejercicio e1 = new Ejercicio();
            e1.setNombre("Press de Banca");
            e1.setDescripcion("Empuje horizontal para pectoral mayor.");
            e1.setNivelDificultad("Principiante");
            e1.setEquipoRequerido("Barra y Banco");
            e1.setVideoUrl("https://youtube.com/link1");
            e1.setEstado(true);

            Ejercicio e2 = new Ejercicio(); // Faltaba el "new"
            e2.setNombre("Sentadilla Goblet");
            e2.setDescripcion("Ejercicio dominante de rodilla para cuádriceps.");
            e2.setNivelDificultad("Principiante");
            e2.setEquipoRequerido("Mancuerna");
            e2.setVideoUrl("https://youtube.com/link2");
            e2.setEstado(true);

            Ejercicio e3 = new Ejercicio();
            e3.setNombre("Peso Muerto Rumano");
            e3.setDescripcion("Bisagra de cadera para isquiotibiales.");
            e3.setNivelDificultad("Intermedio");
            e3.setEquipoRequerido("Barra");
            e3.setVideoUrl("https://youtube.com/link3");
            e3.setEstado(true);

            Ejercicio e4 = new Ejercicio();
            e4.setNombre("Dominadas");
            e4.setDescripcion("Tracción vertical para dorsales.");
            e4.setNivelDificultad("Avanzado");
            e4.setEquipoRequerido("Barra fija");
            e4.setVideoUrl("https://youtube.com/link4");
            e4.setEstado(true);

            ejercicioRepository.saveAll(Arrays.asList(e1, e2, e3, e4));
            System.out.println("--- Base de datos de ElectroGym inicializada con ejercicios NSCA ---");
        }
    }
}