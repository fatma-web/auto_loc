package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Employe;
import tn.esprit.autolocapi.service.Iemployeservice;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final Iemployeservice employeService;

    @GetMapping
    public ResponseEntity<List<Employe>> getAll() {
        return ResponseEntity.ok(employeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employe> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Employe> create(@RequestBody Employe employe) {
        return ResponseEntity.ok(employeService.save(employe));
    }

    @PutMapping
    public ResponseEntity<Employe> update(@RequestBody Employe employe) {
        verifierId(employe);
        return ResponseEntity.ok(employeService.update(employe.getIdEmploye(), employe));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Employe employe) {
        verifierId(employe);
        employeService.deleteById(employe.getIdEmploye());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/desaffecter/{idEmploye}")
    public ResponseEntity<Employe> desaffecter(@PathVariable Long idEmploye) {
        return ResponseEntity.ok(employeService.desaffecterEmploye(idEmploye));
    }

    @PutMapping("/affecter/{idEmploye}/{idAgence}")
    public ResponseEntity<Employe> affecter(@PathVariable Long idEmploye,
                                            @PathVariable Long idAgence) {
        return ResponseEntity.ok(employeService.affecterEmploye(idEmploye, idAgence));
    }

    private void verifierId(Employe employe) {
        if (employe.getIdEmploye() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idEmploye est obligatoire dans le corps JSON");
        }
    }
}
