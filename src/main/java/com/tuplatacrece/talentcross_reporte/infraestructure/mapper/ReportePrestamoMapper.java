package com.tuplatacrece.talentcross_reporte.infraestructure.mapper;

import com.tuplatacrece.talentcross_reporte.domain.ReportePrestamo;
import com.tuplatacrece.talentcross_reporte.domain.ReporteVisualizacion;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.ReporteEmpleadosImporteDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.ReporteVisualizacionesDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.entity.ReportePrestamoEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReportePrestamoMapper {

    ReportePrestamoEntity toEntity(ReportePrestamo reportePrestamo);
    ReportePrestamo toDomain(ReportePrestamoEntity reportePrestamoEntity);
    ReporteEmpleadosImporteDTO toDTO(ReportePrestamo reportePrestamo);
    List<ReporteEmpleadosImporteDTO> toDTOList(List<ReportePrestamo> reportePrestamos);
    ReporteVisualizacionesDTO toDTOVisualizaciones(ReporteVisualizacion reporteVisualizacion);
    List<ReporteVisualizacionesDTO> toDTOListVisualizaciones(List<ReporteVisualizacion> reporteVisualizacionList);

}
