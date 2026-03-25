package com.example.tp1_gestion_drh.entities;

import com.example.tp1_gestion_drh.Enumerations.Sexe;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.boot.cfgxml.spi.LoadedConfig;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long idEmploye;

    @Column(nullable = false,length = 20)
    private  String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(unique = true)
    private  String email;

    @Enumerated(EnumType.STRING)
    private Sexe sexe;

    @Embedded
    @Basic(fetch = FetchType.LAZY)
    private Address address;

    @ManyToOne()
    @JoinColumn(name="idDepartement")
    private Departement departement;

    @ManyToOne()
    @JoinColumn(name = "idProject")
    private Project project;
}
