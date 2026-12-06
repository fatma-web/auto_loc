package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.Ivehiculeservice;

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
}
