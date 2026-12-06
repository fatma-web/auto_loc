package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.service.Ireservationservice;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final Ireservationservice reservationService;

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        return ResponseEntity.ok(reservationService.save(reservation));
    }

    @PutMapping
    public ResponseEntity<Reservation> update(@RequestBody Reservation reservation) {
        verifierId(reservation);
        return ResponseEntity.ok(reservationService.update(reservation.getIdReservation(), reservation));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestBody Reservation reservation) {
        verifierId(reservation);
        reservationService.deleteById(reservation.getIdReservation());
        return ResponseEntity.ok().build();
    }

    private void verifierId(Reservation reservation) {
        if (reservation.getIdReservation() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "idReservation est obligatoire dans le corps JSON");
        }
    }
}
