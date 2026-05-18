package com.vetcare.vetcare.repositories;

import com.vetcare.vetcare.entities.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    List<Mascota> findByEspecieIgnoreCase(String especie);

    @Query(value ="SELECT * FROM mascotas WHERE peso > (SELECT AVG(peso) FROM mascotas)",nativeQuery = true)
    List<Mascota> conPesoSobrePromedio();
    @Query(value = "SELECT * FROM mascotas WHERE LOWER(especie)=LOWER(:especie)",nativeQuery = true)
    List<Mascota> buscarPorEspecie(@Param("especie") String especie);
    @Query(value = "SELECT COUNT(*) FROM mascotas WHERE fecha_nacimiento> CURRENT_DATE- INTERVAL '30 days'",nativeQuery = true)
    Long contarRegistradasUltimoMes();
}
