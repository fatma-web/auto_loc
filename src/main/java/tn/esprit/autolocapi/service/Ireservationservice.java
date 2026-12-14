package tn.esprit.autolocapi.service;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.domain.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface Ireservationservice {
    List<Reservation> findAll();
    Reservation findById(Long id);
    Reservation save(Reservation reservation);
    Reservation update(Long id, Reservation reservation);
    List<Reservation> rechercherDebutApres(LocalDate date);   // 14
    List<Reservation> rechercherFinAvant(LocalDate date);     // 15
    void deleteById(Long id);
    List<Reservation> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> consulterReservations();
    List<ReservationResponseDto> consulterReservationsParClient(Long idClient);
}

