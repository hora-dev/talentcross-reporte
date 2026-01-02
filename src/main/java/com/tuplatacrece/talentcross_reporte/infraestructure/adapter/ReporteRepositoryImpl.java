package com.tuplatacrece.talentcross_reporte.infraestructure.adapter;

import com.tuplatacrece.talentcross_reporte.application.port.ReporteRepository;
import com.tuplatacrece.talentcross_reporte.domain.ReportePrestamo;
import com.tuplatacrece.talentcross_reporte.domain.ReporteVisualizacion;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.EmpleadoResponseDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.PrestamoResponseDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.mapper.ReportePrestamoMapper;
import com.tuplatacrece.talentcross_reporte.infraestructure.mapper.ReporteVisualizacionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ReporteRepositoryImpl implements ReporteRepository {

    private final ReportePrestamoCrudRepository reportePrestamoCrudRepository;
    private final EmpleadoFeignClient empleadoFeignClient;
    private final PrestamoFeignClient prestamoFeignClient;
    private final ReportePrestamoMapper reportePrestamoMapper;
    private final ReporteVisualizacionMapper reporteVisualizacionMapper;
    private final ReporteVisualizacionCrudRepository reporteVisualizacionCrudRepository;

    @Override
    public List<ReportePrestamo> empleadosImporte() {
        List<ReportePrestamo> reporteCreado = new ArrayList<>();
        List<EmpleadoResponseDTO> empleadosHabilitados = empleadoFeignClient.empleadosHabilitados();
        empleadosHabilitados.forEach(empleado -> {
            PrestamoResponseDTO prestamoResponseDTO = prestamoFeignClient.getPrestamo(empleado.dni());
            ReportePrestamo reportePrestamo = new ReportePrestamo();
            reportePrestamo.setDni(prestamoResponseDTO.dni());
            reportePrestamo.setImporte(prestamoResponseDTO.monto());
            reportePrestamo.setFecha(LocalDate.now());
            reportePrestamoCrudRepository.save(reportePrestamoMapper.toEntity(reportePrestamo));
            reporteCreado.add(reportePrestamo);
        });
        return reporteCreado;
    }

    @Override
    public List<ReporteVisualizacion> empleadosConVisualizaciones() {
        List<ReporteVisualizacion> reporteVisualizacionList = new ArrayList<>();
        List<EmpleadoResponseDTO> empleadosHabilitados = empleadoFeignClient.empleadosHabilitados();
        empleadosHabilitados.forEach( empleado -> {
            Integer visualizaciones = prestamoFeignClient.visualizacionesPrestamo(empleado.dni());
            ReporteVisualizacion reporteVisualizacion = new ReporteVisualizacion();
            reporteVisualizacion.setDni(empleado.dni());
            if(visualizaciones > 0) {
                reporteVisualizacion.setVisualizaciones(visualizaciones);
                reporteVisualizacion.setFecha(LocalDate.now());
                reporteVisualizacionCrudRepository.save(reporteVisualizacionMapper.toEntity(reporteVisualizacion));
                reporteVisualizacionList.add(reporteVisualizacion);
            }
        });


        return reporteVisualizacionList;
    }
}
