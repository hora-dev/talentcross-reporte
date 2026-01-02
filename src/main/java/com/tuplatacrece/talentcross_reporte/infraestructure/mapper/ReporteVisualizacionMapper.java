package com.tuplatacrece.talentcross_reporte.infraestructure.mapper;

import com.tuplatacrece.talentcross_reporte.domain.ReporteVisualizacion;
import com.tuplatacrece.talentcross_reporte.infraestructure.dto.ReporteVisualizacionesDTO;
import com.tuplatacrece.talentcross_reporte.infraestructure.entity.ReporteVisualizacionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReporteVisualizacionMapper {
    ReporteVisualizacion toDomain(ReporteVisualizacionEntity reporteVisualizacionEntity);
    ReporteVisualizacionEntity toEntity(ReporteVisualizacion reporteVisualizacion);
    ReporteVisualizacionesDTO toDTO(ReporteVisualizacion reporteVisualizacion);
    List<ReporteVisualizacionesDTO> toDTOList(List<ReporteVisualizacion> reporteVisualizaciones);
}
