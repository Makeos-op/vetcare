package com.vetcare.vetcare.controllers;

import com.vetcare.vetcare.dtos.MascotaRequestDTO;
import com.vetcare.vetcare.dtos.MensajeResponseDTO;
import com.vetcare.vetcare.entities.Mascota;
import com.vetcare.vetcare.services.MascotService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {
    private final MascotService service;

    public MascotaController(MascotService service) {
        this.service = service;
    }
    @PreAuthorize("hasRole('RECEPCIONISTA')")
    @PostMapping("/apellidoPaterno")
    public MensajeResponseDTO registrar(@RequestBody MascotaRequestDTO dto){
        Mascota m = service.registrar(dto);
        return new MensajeResponseDTO(m.getIdMascota(),
                "Mascota registrada correctamente con ID"+ m.getIdMascota());
    }
    @GetMapping("/especie/{especie}")
    public List<Mascota> listarporEspecie(@PathVariable String especie){
        return service.listaPorEspecies(especie);
    }
}
