package com.example.tp1_gestion_drh.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Project {
    @Id
    @GeneratedValue
    private Long idProject;

    @Column(nullable = false, length = 20)
    private String name;

    private Long duration;

    @OneToMany(mappedBy = "project")
    private List<Employe> employeList;
}
