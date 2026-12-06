package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.service.Iclientservice;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final Iclientservice clientService;

    @GetMapping
    public ResponseEntity<List<Client>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Client> create(@RequestBody Client client) {
        return ResponseEntity.ok(clientService.save(client));
    }

    @PutMapping
    public ResponseEntity<Client> update(@RequestBody Client client) {
        verifierId(client);
        return ResponseEntity.ok(clientService.update(client.getIdClient(), client));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Client client) {
        verifierId(client);
        clientService.deleteById(client.getIdClient());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Client client) {
        if (client.getIdClient() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idClient est obligatoire dans le corps JSON");
        }
    }
}
