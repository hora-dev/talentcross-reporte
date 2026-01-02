package com.tuplatacrece.talentcross_reporte.infraestructure.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReporteEmpleadosImporteDTO(Long id,
        String dni,
        BigDecimal importe,
        LocalDate fecha) {
}
