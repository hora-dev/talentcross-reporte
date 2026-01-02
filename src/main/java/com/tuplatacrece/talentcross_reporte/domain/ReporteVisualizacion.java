package com.tuplatacrece.talentcross_reporte.domain;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReporteVisualizacion {
    Long id;
    String dni;
    Integer visualizaciones;
    LocalDate fecha;
}
