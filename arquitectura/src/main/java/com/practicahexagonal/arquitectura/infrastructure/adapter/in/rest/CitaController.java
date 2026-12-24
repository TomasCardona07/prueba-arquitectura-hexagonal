package com.practicahexagonal.arquitectura.infrastructure.adapter.in.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.practicahexagonal.arquitectura.domain.model.Cita;
import com.practicahexagonal.arquitectura.domain.port.in.AgendarCitaUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final AgendarCitaUseCase agendarCitaUseCase;

    CitaController(AgendarCitaUseCase agendarCitaUseCase){
        this.agendarCitaUseCase = agendarCitaUseCase;
    }

    @GetMapping()
    public String hola(){
        return "Holaa";
    }

    @PostMapping("/agendar")
    public ResponseEntity<Cita> agendarCita(@RequestBody Cita cita) {

        return ResponseEntity.ok(agendarCitaUseCase.agendarCita(cita));
    }
    
}
