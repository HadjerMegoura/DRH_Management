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
public class Departement {
    @Id
    @GeneratedValue
    private Long idDepartement;

    @Column(nullable = false, length = 20)
    private  String name;

    @OneToMany(mappedBy = "departement")
    @Basic(fetch = FetchType.EAGER)
    private List<Employe> employeList;

}
