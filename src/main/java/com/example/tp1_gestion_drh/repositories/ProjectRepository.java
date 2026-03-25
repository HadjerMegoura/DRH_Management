package com.example.tp1_gestion_drh.repositories;

import com.example.tp1_gestion_drh.entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
