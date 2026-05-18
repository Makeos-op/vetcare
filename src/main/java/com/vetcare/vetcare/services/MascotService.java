package com.vetcare.vetcare.services;

import com.vetcare.vetcare.dtos.MascotaRequestDTO;
import com.vetcare.vetcare.entities.Dueno;
import com.vetcare.vetcare.entities.Mascota;
import com.vetcare.vetcare.repositories.DuenoRepository;
import com.vetcare.vetcare.repositories.MascotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotService {
    private final MascotaRepository repo;
    private final DuenoRepository duenoRepo;

    public MascotService(MascotaRepository repo, DuenoRepository duenoRepo) {
        this.repo = repo;
        this.duenoRepo = duenoRepo;
    }
    public Mascota registrar(MascotaRequestDTO dto){
        Dueno d = duenoRepo.findById(dto.getIdDueno())
                .orElseThrow(()-> new RuntimeException("Dueño no existe id="+dto.getIdDueno()));
        Mascota m = new Mascota();
        m.setNombre(dto.getNombre());
        m.setEspecie(dto.getEspecie());
        m.setRaza(dto.getRaza());
        m.setFechaNacimiento(dto.getFechaNacimiento());
        m.setPeso(dto.getPeso());
        m.setDueno(d);
        return repo.save(m);
    }
    public List<Mascota> listaPorEspecies(String especie){
        return repo.findByEspecieIgnoreCase(especie);
    }
}
