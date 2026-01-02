package com.tuplatacrece.talentcross_reporte.infraestructure.dto;

public record EmpleadoResponseDTO(Long id, String dni,
                                  boolean habilitado, boolean logueado) {
}