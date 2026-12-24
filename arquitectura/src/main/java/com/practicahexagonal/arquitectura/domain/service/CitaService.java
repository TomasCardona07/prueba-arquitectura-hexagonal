package com.practicahexagonal.arquitectura.domain.service;

import com.practicahexagonal.arquitectura.domain.model.Cita;
import com.practicahexagonal.arquitectura.domain.port.in.AgendarCitaUseCase;
import com.practicahexagonal.arquitectura.domain.port.out.CitaRepositoryPort;

public class CitaService implements AgendarCitaUseCase  { //Interfaz IN
    
    private final CitaRepositoryPort citaRepositoryPort;

    public CitaService(CitaRepositoryPort citaRepositoryPort){
        this.citaRepositoryPort = citaRepositoryPort;
    }

    @Override
    public Cita agendarCita(Cita cita) {
        cita.validar();
        return citaRepositoryPort.guardarCita(cita);
    }
}
