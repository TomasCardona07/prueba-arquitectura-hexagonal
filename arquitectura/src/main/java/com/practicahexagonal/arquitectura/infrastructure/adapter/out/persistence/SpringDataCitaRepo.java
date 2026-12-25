package com.practicahexagonal.arquitectura.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataCitaRepo extends JpaRepository<CitaEntity,Long> {
    
}
