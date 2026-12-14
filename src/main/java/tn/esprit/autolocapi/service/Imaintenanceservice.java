package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Maintenance;
import java.time.LocalDate;
import java.util.List;

public interface Imaintenanceservice {
    List<Maintenance> findAll();
    Maintenance findById(Long id);
    Maintenance save(Maintenance maintenance);
    Maintenance update(Long id, Maintenance maintenance);
    void deleteById(Long id);
    List<Maintenance> rechercherFinEntre(LocalDate debut, LocalDate fin);   // 16
}
