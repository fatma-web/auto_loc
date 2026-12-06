package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.service.Iequipementservice;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final Iequipementservice equipementService;

    @GetMapping
    public ResponseEntity<List<Equipement>> getAll() {
        return ResponseEntity.ok(equipementService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(equipementService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Equipement> create(@RequestBody Equipement equipement) {
        return ResponseEntity.ok(equipementService.save(equipement));
    }

    @PutMapping
    public ResponseEntity<Equipement> update(@RequestBody Equipement equipement) {
        verifierId(equipement);
        return ResponseEntity.ok(equipementService.update(equipement.getIdEquipement(), equipement));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Equipement equipement) {
        verifierId(equipement);
        equipementService.deleteById(equipement.getIdEquipement());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Equipement equipement) {
        if (equipement.getIdEquipement() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idEquipement est obligatoire dans le corps JSON");
        }
    }
}
