package com.tuplatacrece.talentcross_reporte.infraestructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "reporte_prestamo")
@Getter
@Setter
public class ReportePrestamoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String dni;
    BigDecimal importe;
    LocalDate fecha;
}
