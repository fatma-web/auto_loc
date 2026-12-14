package tn.esprit.autolocapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.service.Ireservationservice;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final Ireservationservice reservationService;

    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> consulterReservations() {
        return ResponseEntity.ok(reservationService.consulterReservations());
    }
    @GetMapping("/client/{idClient}")
    public ResponseEntity<List<ReservationResponseDto>> consulterReservationsParClient(@PathVariable Long idClient) {
        return ResponseEntity.ok(reservationService.consulterReservationsParClient(idClient));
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
    @GetMapping("/recherche/debut-apres")                                // 14
    public ResponseEntity<List<Reservation>> debutApres(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(reservationService.rechercherDebutApres(date));
    }

    @GetMapping("/recherche/fin-avant")                                  // 15
    public ResponseEntity<List<Reservation>> finAvant(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(reservationService.rechercherFinAvant(date));
    }
    @GetMapping("/jpql/client/{idClient}")                       // JPQL 2
    public ResponseEntity<List<Reservation>> getReservationsByClient(@PathVariable Long idClient) {
        return ResponseEntity.ok(reservationService.getReservationsByClient(idClient));
    }
}
