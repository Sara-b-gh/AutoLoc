package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IMaintenanceServiceImp implements IMaintenanceService{

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;
    @Override
    public Maintenance ajouterMaintenance(Maintenance maintenance) {

        if (maintenance.getVehicule() != null) {
            Vehicule vehicule = vehiculeRepository
                    .getReferenceById(maintenance.getVehicule().getIdVehicule());

            maintenance.setVehicule(vehicule);
        }

        return maintenanceRepository.save(maintenance);
    }
    @Override
    public Maintenance modifierMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public List<Maintenance> afficherToutesMaintenance() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance afficherMaintenanceById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerMaintenance(Long id) {
        maintenanceRepository.deleteById(id);

    }

    @Override
    public List<Maintenance> retournerMaintenancesEntreDeuxDates(LocalDate dateDebut, LocalDate dateFin) {
        return maintenanceRepository.rechercherEntreDeuxDates(dateDebut, dateFin);
    }
}
