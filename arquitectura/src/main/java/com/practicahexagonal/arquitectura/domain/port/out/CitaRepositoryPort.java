package com.practicahexagonal.arquitectura.domain.port.out;

import com.practicahexagonal.arquitectura.domain.model.Cita;

public interface CitaRepositoryPort {
    public Cita guardarCita(Cita cita);
}
