package com.vetcare.vetcare.repositories;

import com.vetcare.vetcare.entities.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DuenoRepository extends JpaRepository<Dueno, Long> {
    boolean existsByDni(String dni);
}
