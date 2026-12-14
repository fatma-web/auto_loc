package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Maintenance;
import tn.esprit.autolocapi.service.Imaintenanceservice;

import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final Imaintenanceservice maintenanceService;

    @GetMapping
    public ResponseEntity<List<Maintenance>> getAll() {
        return ResponseEntity.ok(maintenanceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Maintenance> create(@RequestBody Maintenance maintenance) {
        return ResponseEntity.ok(maintenanceService.save(maintenance));
    }

    @PutMapping
    public ResponseEntity<Maintenance> update(@RequestBody Maintenance maintenance) {
        verifierId(maintenance);
        return ResponseEntity.ok(maintenanceService.update(maintenance.getIdMaintenance(), maintenance));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Maintenance maintenance) {
        verifierId(maintenance);
        maintenanceService.deleteById(maintenance.getIdMaintenance());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Maintenance maintenance) {
        if (maintenance.getIdMaintenance() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idMaintenance est obligatoire dans le corps JSON");
        }
    }
    @GetMapping("/recherche/fin-entre")                                  // 16
    public ResponseEntity<List<Maintenance>> finEntre(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(maintenanceService.rechercherFinEntre(debut, fin));
    }
}
