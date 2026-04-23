package com.bienfitness.api.service;

import com.bienfitness.api.model.Rutina;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class FitnessService {
    public List<Rutina> listarRutinas() {
        return Arrays.asList(
            new Rutina("Yoga Mañanero", "Flexibilidad y paz mental", 20),
            new Rutina("HIIT Explosivo", "Máxima quema de calorías", 15),
            new Rutina("Powerlifting", "Enfoque en fuerza bruta", 60)
        );
    }
}