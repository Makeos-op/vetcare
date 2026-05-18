package com.vetcare.vetcare.services;

import com.vetcare.vetcare.dtos.DuenoRequestDTO;
import com.vetcare.vetcare.entities.Dueno;
import com.vetcare.vetcare.repositories.DuenoRepository;
import org.springframework.stereotype.Service;

@Service
public class DuenoService {
    private final DuenoRepository repo;

    public DuenoService(DuenoRepository repo) {
        this.repo = repo;
    }
    public Dueno registrar(DuenoRequestDTO dto){
        if(repo.existsByDni(dto.getDni())){
            throw new RuntimeException("Ya existe un dueño con DNI"+ dto.getDni());
        }
        Dueno d = new Dueno();
        d.setNombres(dto.getNombres());
        d.setApellidos(dto.getApellidos());
        d.setDni(dto.getDni());
        d.setTelefono(dto.getTelefono());
        d.setCorreo(dto.getCorreo());
        return repo.save(d);
    }
}
