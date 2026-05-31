package com.espe.inventario.dto;

import com.espe.inventario.entity.HardwareEntity;
import com.espe.inventario.enums.CategoriaHardware;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReporteCategoriaDTO {

    private CategoriaHardware categoria;
    private BigDecimal valorTotal;
    private BigDecimal promedioPrecio;
    private HardwareEntity equipoMasCaro;
}