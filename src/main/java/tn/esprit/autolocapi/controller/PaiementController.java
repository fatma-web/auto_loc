package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Paiement;
import tn.esprit.autolocapi.service.Ipaiementservice;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final Ipaiementservice paiementService;

    @GetMapping
    public ResponseEntity<List<Paiement>> getAll() {
        return ResponseEntity.ok(paiementService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Paiement> create(@RequestBody Paiement paiement) {
        return ResponseEntity.ok(paiementService.save(paiement));
    }

    @PutMapping
    public ResponseEntity<Paiement> update(@RequestBody Paiement paiement) {
        verifierId(paiement);
        return ResponseEntity.ok(paiementService.update(paiement.getIdPaiement(), paiement));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Paiement paiement) {
        verifierId(paiement);
        paiementService.deleteById(paiement.getIdPaiement());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Paiement paiement) {
        if (paiement.getIdPaiement() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idPaiement est obligatoire dans le corps JSON");
        }
    }
}
