package com.tuplatacrece.talentcross_reporte.infraestructure.controller;

import com.tuplatacrece.talentcross_reporte.application.service.ReporteService;
import com.tuplatacrece.talentcross_reporte.domain.ReportePrestamo;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.ReporteEmpleadosImporteDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.ReporteVisualizacionesDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.mapper.ReportePrestamoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reporte")
@RequiredArgsConstructor
public class ReporteController {
    private final ReporteService reporteService;
    private final ReportePrestamoMapper reportePrestamoMapper;

    @GetMapping("/empleadosImporte")
    public List<ReporteEmpleadosImporteDTO> empleadosImporte() {
        return reportePrestamoMapper.toDTOList(reporteService.empleadosImporte());
    }

    @GetMapping("/empleadosConVisualizaciones")
    public List<ReporteVisualizacionesDTO> empleadosConVisualizaciones() {
        return reportePrestamoMapper.toDTOListVisualizaciones(reporteService.empleadosConVisualizaciones());
    }
}
