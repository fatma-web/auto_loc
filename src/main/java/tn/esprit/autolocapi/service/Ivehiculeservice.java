package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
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

    // Atelier Keywords
    List<Vehicule> rechercherParMarque(String marque);                              // 1
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);             // 2
    List<Vehicule> rechercherDisponibles();                                         // 3
    List<Vehicule> rechercherMarqueContient(String texte);                          // 5
    List<Vehicule> rechercherModeleCommencePar(String texte);                       // 6
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);                      // 8
    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);                      // 9
    List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif);                // 10
    List<Vehicule> rechercherMarqueDisponible(String marque);                       // 11
    List<Vehicule> rechercherParDeuxCategories(CategorieVehicule c1, CategorieVehicule c2); // 12
    List<Vehicule> rechercherMarqueEtTarifInferieur(String marque, BigDecimal tarif);       // 13
    List<Vehicule> disponiblesParTarifCroissant();                                  // 17
    List<Vehicule> tousParTarifDecroissant();
    List<Vehicule> getVehiculesByAgence(Long idAgence);// 18
}
