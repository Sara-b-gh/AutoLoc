package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository <Agence,Long> {
    @Query("SELECT a FROM Agence a WHERE a.ville = :ville")
    List<Agence> rechercherParVille(@Param("ville") String ville);

    @Query("SELECT a FROM Agence a WHERE a.nom LIKE CONCAT('%', :nom)")
    List<Agence> rechercherParNomTerminePar(
            @Param("nom") String nom);
}
