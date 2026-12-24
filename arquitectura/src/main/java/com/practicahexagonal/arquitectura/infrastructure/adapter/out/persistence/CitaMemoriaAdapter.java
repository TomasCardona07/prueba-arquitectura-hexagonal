package com.practicahexagonal.arquitectura.infrastructure.adapter.out.persistence;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import com.practicahexagonal.arquitectura.domain.model.Cita;
import com.practicahexagonal.arquitectura.domain.port.out.CitaRepositoryPort;

@Component
public class CitaMemoriaAdapter implements CitaRepositoryPort {

    private final List<Cita> baseDeDatos = new ArrayList<>();

    @Override
    public Cita guardarCita(Cita cita) {

        cita.setId((long) (baseDeDatos.size() + 1));
        baseDeDatos.add(cita);
        return cita;
    }
    
}
