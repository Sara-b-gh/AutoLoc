package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule ,Long> {
    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque")
    List<Vehicule> rechercherParMarque(@Param("marque") String marque);

    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :categorie")
    List<Vehicule> rechercherParCategorie(
            @Param("categorie") CategorieVehicule categorie);

    @Query("SELECT v FROM Vehicule v WHERE v.statut = :statut")
    List<Vehicule> rechercherParStatut(
            @Param("statut") StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v WHERE v.marque LIKE %:marque%")
    List<Vehicule> rechercherParMarqueContenant(
            @Param("marque") String marque);

    @Query("SELECT v FROM Vehicule v WHERE v.modele LIKE :modele%")
    List<Vehicule> rechercherParModeleCommencantPar(
            @Param("modele") String modele);

    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > :tarif")
    List<Vehicule> rechercherParTarifSuperieur(
            @Param("tarif") BigDecimal tarif);

    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier < :tarif")
    List<Vehicule> rechercherParTarifInferieur(
            @Param("tarif") BigDecimal tarif);

    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier >= :tarif")
    List<Vehicule> rechercherParTarifSuperieurOuEgal(
            @Param("tarif") BigDecimal tarif);

    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque AND v.statut = :statut")
    List<Vehicule> rechercherParMarqueEtStatut(
            @Param("marque") String marque,
            @Param("statut") StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v WHERE v.categorie IN :categories")
    List<Vehicule> rechercherParCategories(
            @Param("categories") List<CategorieVehicule> categories);

    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque AND v.tarifJournalier < :tarif")
    List<Vehicule> rechercherParMarqueEtTarifInferieur(
            @Param("marque") String marque,
            @Param("tarif") BigDecimal tarif);

    @Query("SELECT v FROM Vehicule v WHERE v.statut = :statut ORDER BY v.tarifJournalier ASC")
    List<Vehicule> rechercherVehiculesDisponiblesTriesParTarif(
            @Param("statut") StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v ORDER BY v.tarifJournalier DESC")
    List<Vehicule> rechercherVehiculesTriesParTarifDecroissant();}
