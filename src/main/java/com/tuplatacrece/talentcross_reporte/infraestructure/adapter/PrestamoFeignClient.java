package com.tuplatacrece.talentcross_reporte.infraestructure.adapter;

import com.tuplatacrece.talentcross_reporte.infraestructure.dto.PrestamoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "prestamo-ms",
        url = "${services.prestamo-ms.url}"
)
public interface PrestamoFeignClient {

    @GetMapping("/prestamos")
    PrestamoResponseDTO getPrestamo(@RequestParam String dni);

    @GetMapping("/prestamos/visualizaciones")
    Integer visualizacionesPrestamo(@RequestParam String dni);
}
