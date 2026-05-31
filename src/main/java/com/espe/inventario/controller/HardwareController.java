package com.espe.inventario.controller;

import com.espe.inventario.service.HardwareService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hardware")
@RequiredArgsConstructor
public class HardwareController {

    private final HardwareService hardwareService;

    @GetMapping("/reporte/imperativo")
    public Map<String, Object> reporteImperativo() {
        return hardwareService.reporteImperativo();
    }

    @GetMapping("/reporte/funcional")
    public Map<String, Object> reporteFuncional() {
        return hardwareService.reporteFuncional();
    }
}