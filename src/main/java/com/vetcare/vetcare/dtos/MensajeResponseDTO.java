package com.vetcare.vetcare.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MensajeResponseDTO {
    private Long id;
    private String mensaje;
}
