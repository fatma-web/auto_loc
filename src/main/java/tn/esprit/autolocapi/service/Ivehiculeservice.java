package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.util.List;

public interface Ivehiculeservice {
    List<Vehicule> findAll();
    Vehicule findById(Long id);
    Vehicule save(Vehicule vehicule);
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    List<Vehicule> findByStatut(StatutVehicule statut);
    List<Vehicule> findByAgence(Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
