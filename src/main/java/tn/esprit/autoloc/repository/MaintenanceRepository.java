package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {
    @Query("SELECT m FROM Maintenance m WHERE m.dateFin BETWEEN :dateDebut AND :dateFin")
    List<Maintenance> rechercherEntreDeuxDates(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );}
