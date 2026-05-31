package com.espe.inventario.service;

import com.espe.inventario.dto.ReporteCategoriaDTO;
import com.espe.inventario.entity.HardwareEntity;
import com.espe.inventario.enums.CategoriaHardware;
import com.espe.inventario.enums.EstadoHardware;
import com.espe.inventario.repository.HardwareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HardwareService {

    private final HardwareRepository hardwareRepository;
    private final AiService aiService;

    public Map<String, Object> reporteImperativo() {
        List<HardwareEntity> equipos = hardwareRepository.findAll();
        LocalDate limite = LocalDate.now().minusYears(5);

        Map<CategoriaHardware, List<HardwareEntity>> agrupados = new HashMap<>();

        for (HardwareEntity equipo : equipos) {
            if (equipo.getEstado() == EstadoHardware.ACTIVO &&
                    equipo.getFechaCompra().isAfter(limite)) {

                CategoriaHardware categoria = equipo.getCategoria();

                if (!agrupados.containsKey(categoria)) {
                    agrupados.put(categoria, new ArrayList<>());
                }

                agrupados.get(categoria).add(equipo);
            }
        }

        List<ReporteCategoriaDTO> reportes = new ArrayList<>();

        for (CategoriaHardware categoria : agrupados.keySet()) {
            List<HardwareEntity> lista = agrupados.get(categoria);

            BigDecimal total = BigDecimal.ZERO;
            HardwareEntity masCaro = null;

            for (HardwareEntity equipo : lista) {
                total = total.add(equipo.getPrecio());

                if (masCaro == null || equipo.getPrecio().compareTo(masCaro.getPrecio()) > 0) {
                    masCaro = equipo;
                }
            }

            BigDecimal promedio = total.divide(
                    BigDecimal.valueOf(lista.size()),
                    2,
                    RoundingMode.HALF_UP
            );

            reportes.add(ReporteCategoriaDTO.builder()
                    .categoria(categoria)
                    .valorTotal(total)
                    .promedioPrecio(promedio)
                    .equipoMasCaro(masCaro)
                    .build());
        }

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("paradigma", "Imperativo");
        respuesta.put("resumenAI", aiService.generarResumenInventario(reportes.size(), "imperativo"));
        respuesta.put("reporte", reportes);

        return respuesta;
    }

    public Map<String, Object> reporteFuncional() {
        LocalDate limite = LocalDate.now().minusYears(5);

        Map<CategoriaHardware, List<HardwareEntity>> agrupados = hardwareRepository.findAll()
                .stream()
                .filter(e -> e.getEstado() == EstadoHardware.ACTIVO)
                .filter(e -> e.getFechaCompra().isAfter(limite))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria));

        List<ReporteCategoriaDTO> reportes = agrupados.entrySet()
                .stream()
                .map(entry -> {
                    CategoriaHardware categoria = entry.getKey();
                    List<HardwareEntity> equipos = entry.getValue();

                    BigDecimal total = equipos.stream()
                            .map(HardwareEntity::getPrecio)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal promedio = total.divide(
                            BigDecimal.valueOf(equipos.size()),
                            2,
                            RoundingMode.HALF_UP
                    );

                    HardwareEntity masCaro = equipos.stream()
                            .max(Comparator.comparing(HardwareEntity::getPrecio))
                            .orElse(null);

                    return ReporteCategoriaDTO.builder()
                            .categoria(categoria)
                            .valorTotal(total)
                            .promedioPrecio(promedio)
                            .equipoMasCaro(masCaro)
                            .build();
                })
                .collect(Collectors.toList());

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("paradigma", "Funcional/Declarativo");
        respuesta.put("resumenAI", aiService.generarResumenInventario(reportes.size(), "funcional/declarativo"));
        respuesta.put("reporte", reportes);

        return respuesta;
    }
}