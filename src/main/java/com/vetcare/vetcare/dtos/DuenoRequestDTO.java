package com.vetcare.vetcare.dtos;

import lombok.Data;

@Data
public class DuenoRequestDTO {
    private String nombres;
    private String apellidos;
    private String dni;
    private String telefono;
    private String correo;
}

