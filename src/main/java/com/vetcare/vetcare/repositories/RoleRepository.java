package com.vetcare.vetcare.repositories;

import com.vetcare.vetcare.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
