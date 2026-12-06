package tn.esprit.autolocapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Contrat;
import tn.esprit.autolocapi.service.Icontratservice;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
@Tag(name="gestion de contrats",description="crud")
public class ContratController {

    private final Icontratservice contratService;
    @GetMapping
    public ResponseEntity<List<Contrat>> getAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getById(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.findById(id));
    }
    @Operation(summary="ajouter un contrat")

    @PostMapping
    public ResponseEntity<Contrat> create(@RequestBody Contrat contrat) {
        return ResponseEntity.ok(contratService.save(contrat));
    }

    @PutMapping
    public ResponseEntity<Contrat> update(@RequestBody Contrat contrat) {
        verifierId(contrat);
        return ResponseEntity.ok(contratService.update(contrat.getIdContrat(), contrat));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Contrat contrat) {
        verifierId(contrat);
        contratService.deleteById(contrat.getIdContrat());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Contrat contrat) {
        if (contrat.getIdContrat() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idContrat est obligatoire dans le corps JSON");
        }
    }
}
