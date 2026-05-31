# Comparativa de Paradigmas de Programación
## Resolución Algorítmica en Spring Boot 3.4+

Este proyecto implementa un módulo de inventario para ESPE-Tech, orientado al análisis de equipos tecnológicos de laboratorio.

## Objetivo

Procesar registros de hardware para obtener reportes analíticos de disponibilidad y valoración, aplicando dos enfoques de programación:

- Paradigma imperativo
- Paradigma funcional/declarativo con Java Streams API

## Entidad principal

La entidad `HardwareEntity` contiene los siguientes atributos:

- id
- modelo
- categoria
- precio
- fechaCompra
- estado

## Problema algorítmico

El sistema filtra los equipos que cumplen estas condiciones:

- Comprados en los últimos 5 años
- Estado ACTIVO

Luego realiza:

- Agrupación por categoría
- Cálculo del valor total por categoría
- Cálculo del promedio de precio por categoría
- Identificación del equipo más caro por categoría

## Endpoints REST

### Reporte imperativo

GET /api/hardware/reporte/imperativo

### Reporte funcional

GET /api/hardware/reporte/funcional

## Comparativa de enfoques

### Paradigma imperativo

El enfoque imperativo utiliza estructuras tradicionales como `for`, `if`, `else`, mapas, listas y acumuladores manuales.

Ventajas:

- Permite observar paso a paso cómo se procesa la información.
- Es útil para comprender la lógica interna del algoritmo.
- Facilita el control detallado del flujo de ejecución.

Desventajas:

- Requiere más líneas de código.
- Puede volverse repetitivo.
- Su mantenimiento es más complejo cuando la lógica crece.

### Paradigma funcional/declarativo

El enfoque funcional utiliza `Stream`, `filter`, `collect`, `groupingBy`, `map`, `reduce`, `max` y `Comparator`.

Ventajas:

- Reduce la cantidad de código.
- Mejora la legibilidad cuando se domina Streams API.
- Facilita el mantenimiento al expresar directamente qué se desea obtener.

Desventajas:

- Puede ser más difícil de entender para estudiantes que recién empiezan con Java Streams.
- Si se abusa de las operaciones encadenadas, puede perder claridad.

## Comparación general

| Criterio | Imperativo | Funcional/Declarativo |
|---|---|---|
| Líneas de código | Mayor cantidad | Menor cantidad |
| Legibilidad | Clara pero extensa | Más compacta |
| Mantenimiento | Más difícil | Más sencillo |
| Control del flujo | Alto | Medio |
| Uso moderno de Java | Básico | Avanzado |

## Conclusión

Ambos enfoques resuelven correctamente el problema planteado. Sin embargo, el paradigma funcional/declarativo resulta más adecuado para operaciones de filtrado, agrupación y cálculo sobre colecciones grandes, ya que permite escribir código más compacto, expresivo y mantenible.

El paradigma imperativo sigue siendo importante porque ayuda a comprender el funcionamiento interno del algoritmo, especialmente en procesos donde se requiere controlar manualmente cada paso.