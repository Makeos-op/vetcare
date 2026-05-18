package com.vetcare.vetcare.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MascotaRequestDTO {
    private String nombre;
    private String especie;
    private String raza;
    private LocalDate fechaNacimiento;
    private Double peso;
    private Long IdDueno;
}
