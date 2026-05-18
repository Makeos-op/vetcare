package com.vetcare.vetcare.services;

import com.vetcare.vetcare.dtos.CitaRequestDTO;
import com.vetcare.vetcare.entities.Cita;
import com.vetcare.vetcare.entities.Mascota;
import com.vetcare.vetcare.repositories.CitaRepository;
import com.vetcare.vetcare.repositories.MascotaRepository;
import org.springframework.stereotype.Service;

@Service
public class CitaService {
    private final CitaRepository repo;
    private final MascotaRepository mascotaRepo;

    public CitaService(CitaRepository repo, MascotaRepository mascotaRepo) {
        this.repo = repo;
        this.mascotaRepo = mascotaRepo;
    }

    public Cita Registrar(CitaRequestDTO dto){
        Mascota m = mascotaRepo.findById(dto.getIdMascote())
                .orElseThrow(()-> new RuntimeException("Mascota no exite id="+dto.getIdMascote()));
        Cita c = new Cita();
        c.setFechaCita(dto.getFechaCita());
        c.setHoracita(dto.getHoraCita());
        c.setMotivo(dto.getMotivo());
        c.setVeterinarioNombre(dto.getVeterinarioNombre());
        c.setEstado("Programada");
        c.setMascota(m);
        return repo.save(c);
    }
}
