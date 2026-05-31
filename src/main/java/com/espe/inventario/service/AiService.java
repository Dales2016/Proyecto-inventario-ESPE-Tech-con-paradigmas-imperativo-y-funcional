package com.espe.inventario.service;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    public String generarResumenInventario(int totalCategorias, String paradigma) {
        return "Resumen de Inventario generado con enfoque " + paradigma +
                ": se analizaron los equipos activos comprados en los últimos 5 años, " +
                "agrupando la información en " + totalCategorias +
                " categorías para calcular valoración total, promedio y equipo más caro.";
    }
}