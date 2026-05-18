package com.vetcare.vetcare.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "duenos")
public class Dueno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idDueno;

    @Column (nullable = false,length = 80)
    private String nombres;
    @Column (nullable = false,length = 80)
    private String apellidos;

    @Column (unique = true,length = 8,nullable = false)
    private String dni;

    private String telefono;
    private String correo;
}
