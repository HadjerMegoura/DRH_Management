package com.example.tp1_gestion_drh;

import com.example.tp1_gestion_drh.Enumerations.Sexe;
import com.example.tp1_gestion_drh.entities.Address;
import com.example.tp1_gestion_drh.entities.Departement;
import com.example.tp1_gestion_drh.entities.Employe;
import com.example.tp1_gestion_drh.entities.Project;
import com.example.tp1_gestion_drh.repositories.DepartementRepository;
import com.example.tp1_gestion_drh.repositories.EmployeRepository;
import com.example.tp1_gestion_drh.repositories.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Date;
import java.util.List;


@SpringBootApplication
public class Tp1GestionDrhApplication implements CommandLineRunner {
    @Autowired
    ProjectRepository projectRepository;
    @Autowired
    EmployeRepository employeRepository;
    @Autowired
    DepartementRepository departementRepository;

    public static void main(String[] args) {
        SpringApplication.run(Tp1GestionDrhApplication.class, args);
    }

    @Override
    public void run(String...args) throws Exception {
        projectRepository.save(new Project((Long) null,"project 1", 60L, null));
        projectRepository.save(new Project((Long) null,"project 2", 60L, null));

        departementRepository.save(new Departement(null,"production", null ));
        departementRepository.save(new Departement(null,"commercial", null ));

        employeRepository.save(new Employe(null,"employe1", Date.valueOf("1989-04-20"),"empl1@esi.com", Sexe.Mme,null, null, null ));
        employeRepository.save(new Employe(null,"employe2", Date.valueOf("1989-04-20"),"empl2@gmail.com", Sexe.Mme,null, null, null ));
        employeRepository.save(new Employe(null,"employe3", Date.valueOf("1989-04-20"),"empl3@gmail.com", Sexe.Mme,null, null, null ));

        Employe employe1 = employeRepository.findById(1L).get();
        Employe employe2 = employeRepository.findById(2L).get();
        Employe employe3 = employeRepository.findById(3L).get();

        Project project1 = projectRepository.findById(1L).get();

        Departement departement1 = departementRepository.findById(1L).get();
        Departement departement2 = departementRepository.findById(2L).get();

        employe1.setAddress(new Address(05L,"gosbat","BATNA"));
        employe1.setDepartement(departement1);
        employe2.setDepartement(departement2);
        employe3.setDepartement(departement1);
        employe1.setProject(project1);
        employeRepository.save(employe1);
        employeRepository.save(employe2);
        employeRepository.save(employe3);


        Integer MmEmployees = employeRepository.findEmployeesNumberByGender(Sexe.Mme);
        List<Employe> esiEmploy = employeRepository.findEmployeByEmailEndingWith("esi.com");
        System.out.println( MmEmployees);
        for (Employe e : esiEmploy) {
            System.out.println(e.getName());
        }


    }
}

