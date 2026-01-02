package com.tuplatacrece.talentcross_reporte.infraestructure.configuration;

import com.tuplatacrece.talentcross_reporte.application.port.ReporteRepository;
import com.tuplatacrece.talentcross_reporte.application.service.ReporteService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public ReporteService reporteService(ReporteRepository reporteRepository) {
        return new ReporteService(reporteRepository);
    }
}
