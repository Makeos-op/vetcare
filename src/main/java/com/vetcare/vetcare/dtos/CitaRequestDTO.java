package com.vetcare.vetcare.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CitaRequestDTO {
    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String veterinarioNombre;
    private String motivo;
    private Long idMascote;
}
