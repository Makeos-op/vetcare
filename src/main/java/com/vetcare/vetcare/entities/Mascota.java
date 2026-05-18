package com.vetcare.vetcare.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "mascotas")
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMascota;

    @Column (nullable = false,length = 60)
    private String nombre;

    @Column (nullable = false,length = 40)
    private String especie;

    private String raza;
    private LocalDate fechaNacimiento;
    private Double peso;

    //Conexiones
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDueno", nullable = false)
    private Dueno dueno;
}
