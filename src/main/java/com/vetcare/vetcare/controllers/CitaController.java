package com.vetcare.vetcare.controllers;

import com.vetcare.vetcare.dtos.CitaRequestDTO;
import com.vetcare.vetcare.dtos.MensajeResponseDTO;
import com.vetcare.vetcare.entities.Cita;
import com.vetcare.vetcare.services.CitaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/citas")
public class CitaController {
    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }
    @PreAuthorize("HasRole('VETERINARIO')")
    @PostMapping("/apellidoPaterno")
    public MensajeResponseDTO registrar(@RequestBody CitaRequestDTO dto){
        Cita c= service.Registrar(dto);
        return new MensajeResponseDTO(c.getIdCita(),
                "Cita programada correctamente con ID"+c.getIdCita());
    }
}
