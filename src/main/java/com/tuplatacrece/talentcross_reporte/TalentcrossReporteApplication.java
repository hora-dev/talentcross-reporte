package com.tuplatacrece.talentcross_reporte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TalentcrossReporteApplication {

	public static void main(String[] args) {
		SpringApplication.run(TalentcrossReporteApplication.class, args);
	}

}
