package com.practicahexagonal.arquitectura.domain.port.in;

import com.practicahexagonal.arquitectura.domain.model.Cita;

public interface AgendarCitaUseCase {
    public Cita agendarCita(Cita cita);
}
