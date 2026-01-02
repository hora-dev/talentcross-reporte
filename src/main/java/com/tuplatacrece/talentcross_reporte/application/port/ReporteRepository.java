package com.tuplatacrece.talentcross_reporte.application.port;


import com.tuplatacrece.talentcross_reporte.domain.ReportePrestamo;
import com.tuplatacrece.talentcross_reporte.domain.ReporteVisualizacion;

import java.util.List;

public interface ReporteRepository {
    List<ReportePrestamo> empleadosImporte();
    List<ReporteVisualizacion> empleadosConVisualizaciones();
}
