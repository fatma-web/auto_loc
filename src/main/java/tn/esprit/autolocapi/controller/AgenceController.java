package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.service.Iagenceservice;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final Iagenceservice agenceService;

    @GetMapping
    public ResponseEntity<List<Agence>> getAll() {
        return ResponseEntity.ok(agenceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> getById(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Agence> create(@RequestBody Agence agence) {
        return ResponseEntity.ok(agenceService.save(agence));
    }

    @PostMapping("/ajouter-avec-vehicules")
    public ResponseEntity<Agence> ajouterAvecVehicules(@RequestBody Agence agence) {
        return ResponseEntity.ok(agenceService.ajouterAgenceEtAffecterVehicules(agence));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agence> update(@PathVariable Long id, @RequestBody Agence agence) {
        return ResponseEntity.ok(agenceService.update(id, agence));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agenceService.deleteById(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/recherche/ville")                                      // 4
    public ResponseEntity<List<Agence>> parVille(@RequestParam String ville) {
        return ResponseEntity.ok(agenceService.rechercherParVille(ville));
    }

    @GetMapping("/recherche/nom-finit")                                  // 7
    public ResponseEntity<List<Agence>> nomFinit(@RequestParam String texte) {
        return ResponseEntity.ok(agenceService.rechercherNomFinitPar(texte));
    }
    @GetMapping("/jpql/count-vehicules")                         // JPQL 3
    public ResponseEntity<List<Object[]>> countVehiculesByAgence() {
        return ResponseEntity.ok(agenceService.countVehiculesByAgence());
    }
}
