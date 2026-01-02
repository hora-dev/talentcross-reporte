package com.tuplatacrece.talentcross_reporte.infraestructure.adapter;

import com.tuplatacrece.talentcross_reporte.infraestructure.dto.EmpleadoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "empleado-ms",
        url = "${services.empleado-ms.url}"
)
public interface EmpleadoFeignClient {

    @GetMapping("/login/logueados")
    List<EmpleadoResponseDTO> logueados();

    @GetMapping("/empleado/empleadosHabilitados")
    List<EmpleadoResponseDTO> empleadosHabilitados();
}