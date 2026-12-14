package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.Ivehiculeservice;
import org.springframework.format.annotation.DateTimeFormat; // (pas nécessaire ici, seulement pour Reservation/Maintenance)
import tn.esprit.autolocapi.domain.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final Ivehiculeservice vehiculeService;

    @GetMapping
    public ResponseEntity<List<Vehicule>> getAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Vehicule>> getByStatut(@PathVariable StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.findByStatut(statut));
    }

    @GetMapping("/agence/{idAgence}")
    public ResponseEntity<List<Vehicule>> getByAgence(@PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.findByAgence(idAgence));
    }

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.save(vehicule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.update(id, vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(@PathVariable Long idVehicule,
                                                       @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(@PathVariable Long idVehicule,
                                                          @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }
    // ===== Atelier Keywords =====

    @GetMapping("/recherche/marque")                                     // 1
    public ResponseEntity<List<Vehicule>> parMarque(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarque(marque));
    }

    @GetMapping("/recherche/categorie")                                  // 2
    public ResponseEntity<List<Vehicule>> parCategorie(@RequestParam CategorieVehicule categorie) {
        return ResponseEntity.ok(vehiculeService.rechercherParCategorie(categorie));
    }

    @GetMapping("/recherche/disponibles")                                // 3
    public ResponseEntity<List<Vehicule>> disponibles() {
        return ResponseEntity.ok(vehiculeService.rechercherDisponibles());
    }

    @GetMapping("/recherche/marque-contient")                            // 5
    public ResponseEntity<List<Vehicule>> marqueContient(@RequestParam String texte) {
        return ResponseEntity.ok(vehiculeService.rechercherMarqueContient(texte));
    }

    @GetMapping("/recherche/modele-commence")                            // 6
    public ResponseEntity<List<Vehicule>> modeleCommence(@RequestParam String texte) {
        return ResponseEntity.ok(vehiculeService.rechercherModeleCommencePar(texte));
    }

    @GetMapping("/recherche/tarif-superieur")                            // 8
    public ResponseEntity<List<Vehicule>> tarifSuperieur(
        @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherTarifSuperieur(tarif));
    }

    @GetMapping("/recherche/tarif-inferieur")                            // 9
    public ResponseEntity<List<Vehicule>> tarifInferieur(
        @RequestParam(defaultValue = "50") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherTarifInferieur(tarif));
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal")                    // 10
    public ResponseEntity<List<Vehicule>> tarifSuperieurOuEgal(
        @RequestParam(defaultValue = "80") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherTarifSuperieurOuEgal(tarif));
    }

    @GetMapping("/recherche/marque-disponible")                          // 11
    public ResponseEntity<List<Vehicule>> marqueDisponible(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.rechercherMarqueDisponible(marque));
    }

    @GetMapping("/recherche/deux-categories")                            // 12
    public ResponseEntity<List<Vehicule>> deuxCategories(
        @RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
        @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return ResponseEntity.ok(vehiculeService.rechercherParDeuxCategories(categorie1, categorie2));
    }

    @GetMapping("/recherche/marque-tarif-inferieur")                     // 13
    public ResponseEntity<List<Vehicule>> marqueTarifInferieur(
        @RequestParam String marque,
        @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherMarqueEtTarifInferieur(marque, tarif));
    }

    @GetMapping("/tri/disponibles-tarif-croissant")                      // 17
    public ResponseEntity<List<Vehicule>> disponiblesTarifCroissant() {
        return ResponseEntity.ok(vehiculeService.disponiblesParTarifCroissant());
    }

    @GetMapping("/tri/tarif-decroissant")                                // 18
    public ResponseEntity<List<Vehicule>> tarifDecroissant() {
        return ResponseEntity.ok(vehiculeService.tousParTarifDecroissant());
    }
    @GetMapping("/jpql/agence/{idAgence}")                       // JPQL 1
    public ResponseEntity<List<Vehicule>> getVehiculesByAgence(@PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.getVehiculesByAgence(idAgence));
    }
}
