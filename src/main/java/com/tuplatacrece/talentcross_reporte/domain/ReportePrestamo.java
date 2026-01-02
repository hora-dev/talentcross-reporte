package com.tuplatacrece.talentcross_reporte.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReportePrestamo {
    Long id;
    String dni;
    BigDecimal importe;
    LocalDate fecha;
}
