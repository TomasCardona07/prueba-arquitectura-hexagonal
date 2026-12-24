package com.practicahexagonal.arquitectura.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.practicahexagonal.arquitectura.domain.port.in.AgendarCitaUseCase;
import com.practicahexagonal.arquitectura.domain.port.out.CitaRepositoryPort;
import com.practicahexagonal.arquitectura.domain.service.CitaService;

@Configuration
public class BeanConfig {
    
    @Bean
    AgendarCitaUseCase agendarCitaUseCase(CitaRepositoryPort citaRepositoryPort){
        return new CitaService(citaRepositoryPort);
    }
}
