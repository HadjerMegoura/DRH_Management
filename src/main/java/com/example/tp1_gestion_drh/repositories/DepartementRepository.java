package com.example.tp1_gestion_drh.repositories;

import com.example.tp1_gestion_drh.entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepository extends JpaRepository<Departement,Long> {
}
