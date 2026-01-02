package com.tuplatacrece.talentcross_reporte.application.service;

import com.tuplatacrece.talentcross_reporte.application.port.ReporteRepository;
import com.tuplatacrece.talentcross_reporte.domain.ReportePrestamo;
import com.tuplatacrece.talentcross_reporte.domain.ReporteVisualizacion;

import java.util.List;

public class ReporteService {
    private ReporteRepository reporteRepository;

    public ReporteService(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    public List<ReportePrestamo> empleadosImporte() {
        return reporteRepository.empleadosImporte();
    }

    public List<ReporteVisualizacion> empleadosConVisualizaciones() {
        return reporteRepository.empleadosConVisualizaciones();
    }
}
