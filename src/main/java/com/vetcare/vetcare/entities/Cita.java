package com.vetcare.vetcare.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "citas")
public class Cita {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long idCita;

    @Column(nullable = false)
    private LocalDate fechaCita;

    @Column(nullable = false)
    private LocalTime horacita;

    private String motivo;

    @Column(length = 20)
    private String estado;

    private String veterinarioNombre;

    //Conexiones
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMascota", nullable = false)
    private Mascota mascota;
}

