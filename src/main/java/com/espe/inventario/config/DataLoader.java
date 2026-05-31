package com.espe.inventario.config;

import com.espe.inventario.entity.HardwareEntity;
import com.espe.inventario.enums.CategoriaHardware;
import com.espe.inventario.enums.EstadoHardware;
import com.espe.inventario.repository.HardwareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final HardwareRepository hardwareRepository;

    @Override
    public void run(String... args) {
        Random random = new Random();

        CategoriaHardware[] categorias = CategoriaHardware.values();
        EstadoHardware[] estados = EstadoHardware.values();

        for (int i = 1; i <= 10000; i++) {
            HardwareEntity hardware = HardwareEntity.builder()
                    .modelo("Modelo-" + i)
                    .categoria(categorias[random.nextInt(categorias.length)])
                    .precio(BigDecimal.valueOf(500 + random.nextInt(4500)))
                    .fechaCompra(LocalDate.now().minusYears(random.nextInt(10)))
                    .estado(estados[random.nextInt(estados.length)])
                    .build();

            hardwareRepository.save(hardware);
        }

        System.out.println("✅ Se cargaron 10.000 registros de hardware correctamente.");
    }
}