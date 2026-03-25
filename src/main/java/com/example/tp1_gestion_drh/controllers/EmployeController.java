package com.example.tp1_gestion_drh.controllers;

import com.example.tp1_gestion_drh.Enumerations.Sexe;
import com.example.tp1_gestion_drh.entities.Employe;
import com.example.tp1_gestion_drh.repositories.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController()
@RequestMapping("/rsu")
public class EmployeController {
    @Autowired
    private EmployeRepository employeRepository;

    @GetMapping("/departement/employe-projet")
    public List<Object[]> getEmplyeeAndProjectByDepartement(@RequestParam("dn") String departementName) {
      return employeRepository.getEmployeeAndProjectByDepartement(departementName);
    }

    @PostMapping("/employe")
    public int addEmployeWithDepartement(@RequestParam("depId") Long departementId) {
        return employeRepository.addEmploye("newemploye", Date.valueOf("1989-04-20"),"emplnew@gmail.com", "Mme",departementId );
    }

    @PostMapping("/employe2")
    public int addEmploye(@RequestBody Employe employe) {
        return employeRepository.addFullEmploye(
                employe.getName(),
                Date.valueOf(employe.getDate().toString()),
                employe.getEmail(),
                employe.getSexe().name(),
                employe.getProject().getIdProject(),
                employe.getDepartement().getIdDepartement()
        );
    }

    @PutMapping("/employe/{id}")
    public int updateEmploye(@PathVariable("id") Long id, @RequestBody Employe employe) {
        return employeRepository.updateEmploye(id,   employe.getName(),
                employe.getDate(),
                employe.getEmail(),
                employe.getSexe().name(),
                employe.getProject().getIdProject(),
                employe.getDepartement().getIdDepartement());

    }


    @PatchMapping("/employe/{id}")
    public int patchEmploye(@PathVariable("id") Long id, @RequestBody Employe employe) {
        return employeRepository.updateEmploye(id,   employe.getName(),
                employe.getDate(),
                employe.getEmail(),
                employe.getSexe().name(),
                employe.getProject().getIdProject(),
                employe.getDepartement().getIdDepartement());

    }

    @PutMapping("/employe/{idEmploye}/{idProject}")
    public int updateEmployeProject(@PathVariable("idEmploye") Long idEmploye, @PathVariable("idProject") Long projectId) {
        return employeRepository.updateEmployeProject(idEmploye, projectId);


    }

    @DeleteMapping("/employe/{idEmploye}/{idProject}")
    public int deleteEmpoloye(@PathVariable("idEmploye") Long idEmploye, @PathVariable("idProject") Long projectId) {
        return employeRepository.deleteEmployeByIdAndProject(idEmploye, projectId);


    }
}
