package com.bienfitness.api.controller;

import com.bienfitness.api.model.Rutina;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/rutinas")
public class FitnessController {

    @GetMapping
    public List<Rutina> obtenerRutinas() {
        // Datos de ejemplo basados en tu plan de Fitness y Bienestar
        return Arrays.asList(
            new Rutina("Cardio Express", "30 min de alta intensidad", 30),
            new Rutina("Fuerza Total", "Rutina de pesas para todo el cuerpo", 45),
            new Rutina("Estiramiento", "Mejora de flexibilidad y postura", 15)
        );
    }
}