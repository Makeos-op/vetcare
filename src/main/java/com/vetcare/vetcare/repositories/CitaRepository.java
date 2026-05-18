package com.vetcare.vetcare.repositories;

import com.vetcare.vetcare.entities.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    @Query("SELECT c.fechaCita, COUNT(c) FROM Cita c Group BY c.fechaCita Order By c.fechaCita")
    List<Object[]> contarCitasPorFecha();
    @Query("SELECT c FROM Cita c Where c.mascota.nombre =:nombreMascota")
    List<Cita> buscarPorNombreMascota(@Param("nombreMascota") String nombreMascota);
    @Query("SELECT COUNT(c) FROM Cita c WHERE c.veterinarioNombre =:vet AND c.fechaCita =:fecha")
    Long contarPorVeterinarioYFecha(@Param("vet") String vet,@Param("fecha") LocalDate fecha);
}
