package com.example.tp1_gestion_drh.repositories;

import com.example.tp1_gestion_drh.Enumerations.Sexe;
import com.example.tp1_gestion_drh.entities.Employe;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Date;
import java.util.List;

@RepositoryRestResource
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    List<Employe> findEmployeByEmailEndingWith(String email);

    @Query("select count(e) from Employe e where e.sexe = :sexe")
    Integer findEmployeesNumberByGender(@Param("sexe") Sexe sexe);

    @Query("SELECT e.idEmploye, p.name FROM Employe e JOIN e.project p JOIN e.departement d WHERE d.name = :departementName")
    List<Object[]> getEmployeeAndProjectByDepartement(@Param("departementName") String departementName);

    @Transactional
    @Modifying
    @Query(
            value = "INSERT INTO employe (name, date, email, sexe, id_departement) " +
                    "VALUES (:nom, :date, :email, :sexe, :depId)",
            nativeQuery = true
    )
    int addEmploye(
            @Param("nom") String nom,
            @Param("date") Date date,
            @Param("email") String email,
            @Param("sexe") String sexe,
            @Param("depId") Long depId
    );

    @Transactional
    @Modifying
    @Query(
            value = "INSERT INTO employe (name, date, email, sexe, id_project, id_departement) " +
                    "VALUES (:name, :date, :email, :sexe, :projectId, :depId)",
            nativeQuery = true
    )
    int addFullEmploye(
            @Param("name") String name,
            @Param("date") Date date,
            @Param("email") String email,
            @Param("sexe") String sexe,
            @Param("projectId") Long projectId,
            @Param("depId") Long depId
    );

    @Transactional
    @Modifying
    @Query(
            value = "UPDATE employe SET " +
                    "name = :name, " +
                    "date = :date, " +
                    "email = :email, " +
                    "sexe = :sexe, " +
                    "id_project = :projectId, " +
                    "id_departement = :depId " +
                    "WHERE id_employe = :idEmploye",
            nativeQuery = true
    )
    int updateEmploye(
            @Param("idEmploye") Long idEmploye,
            @Param("name") String name,
            @Param("date") Date date,
            @Param("email") String email,
            @Param("sexe") String sexe,
            @Param("projectId") Long projectId,
            @Param("depId") Long depId
    );

    @Transactional
    @Modifying
    @Query(
            value = "UPDATE employe SET " +
                    "id_project = :projectId " +
                    "WHERE id_employe = :idEmploye",
            nativeQuery = true
    )
    int updateEmployeProject( @Param("idEmploye") Long idEmploye,@Param("projectId") Long projectId);


    @Transactional
    @Modifying
    @Query(
            value = "DELETE FROM employe " +
                    "WHERE id_employe = :idEmploye AND id_project = :projectId",
            nativeQuery = true
    )
    int deleteEmployeByIdAndProject(
            @Param("idEmploye") Long idEmploye,
            @Param("projectId") Long projectId
    );
}
