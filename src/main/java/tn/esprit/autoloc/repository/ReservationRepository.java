package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    @Query("SELECT r FROM Reservation r WHERE r.dateDebut > :date")
    List<Reservation> rechercherParDateDebutApres(
            @Param("date") LocalDate date);

    @Query("SELECT r FROM Reservation r WHERE r.dateFin < :date")
    List<Reservation> rechercherParDateFinAvant(
            @Param("date") LocalDate date
    );
}
