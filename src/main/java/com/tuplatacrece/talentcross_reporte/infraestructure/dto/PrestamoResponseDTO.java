package com.tuplatacrece.talentcross_reporte.infraestructure.dto;

import java.math.BigDecimal;

public record PrestamoResponseDTO(Long id, String dni, BigDecimal monto, Integer visualizaciones) { }
