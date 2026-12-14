package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Iagenceserviceimp implements Iagenceservice {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Agence introuvable : " + id));
    }

    @Override
    public Agence save(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existant = findById(id);
        existant.setNom(agence.getNom());
        existant.setVille(agence.getVille());
        existant.setAdresse(agence.getAdresse());
        existant.setTelephone(agence.getTelephone());
        return agenceRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        findById(id);
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        // 1. On met de côté les véhicules reçus dans le JSON
        List<Vehicule> vehicules = agence.getVehicules() == null
            ? new ArrayList<>()
            : new ArrayList<>(agence.getVehicules());
        agence.setVehicules(new ArrayList<>());

        // 2. On enregistre l'agence
        Agence agenceSauvegardee = agenceRepository.save(agence);

        // 3. On enregistre chaque véhicule, puis on l'affecte à l'agence
        for (Vehicule vehicule : vehicules) {
            Vehicule v = vehiculeRepository.save(vehicule);
            v.setAgence(agenceSauvegardee);
            vehiculeRepository.save(v);
            agenceSauvegardee.getVehicules().add(v);
        }
        return agenceSauvegardee;
    }
    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> rechercherNomFinitPar(String texte) {
        return agenceRepository.findByNomEndingWith(texte);
    }
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }

}
