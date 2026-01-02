package com.tuplatacrece.talentcross_reporte.infraestructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="reporte_visualizacion")
@Getter
@Setter
public class ReporteVisualizacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String dni;
    Integer visualizaciones;
    LocalDate fecha;

}
