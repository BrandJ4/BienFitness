package com.bienfitness.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Genera Getters, Setters, toString, etc.
@AllArgsConstructor // Genera el constructor con todos los campos
@NoArgsConstructor // Genera el constructor vacío necesario para Spring
public class Rutina {
    private String nombre;
    private String descripcion;
    private int duracionMinutos;
}

