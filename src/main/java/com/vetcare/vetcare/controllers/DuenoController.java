package com.vetcare.vetcare.controllers;

import com.vetcare.vetcare.dtos.DuenoRequestDTO;
import com.vetcare.vetcare.dtos.MensajeResponseDTO;
import com.vetcare.vetcare.entities.Dueno;
import com.vetcare.vetcare.services.DuenoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/duenos")
public class DuenoController {
    private final DuenoService service;

    public DuenoController(DuenoService service) {
        this.service = service;
    }
    @PreAuthorize("hasRole('RECEPCIONISTA')")
    @PostMapping("/apellidoPaterno")
    public MensajeResponseDTO registrar(@RequestBody DuenoRequestDTO dto){
        Dueno d = service.registrar(dto);
        return new MensajeResponseDTO(d.getIdDueno(),
                "Dueño registrado correctamente con ID "+d.getIdDueno());
    }
}

