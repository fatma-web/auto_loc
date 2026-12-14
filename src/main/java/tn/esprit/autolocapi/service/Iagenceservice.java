package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

public interface Iagenceservice {
    List<Agence> findAll();
    Agence findById(Long id);
    Agence save(Agence agence);
    Agence update(Long id, Agence agence);
    void deleteById(Long id);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    List<Agence> rechercherParVille(String ville);       // 4
    List<Agence> rechercherNomFinitPar(String texte);    // 7
    List<Object[]> countVehiculesByAgence();
}
