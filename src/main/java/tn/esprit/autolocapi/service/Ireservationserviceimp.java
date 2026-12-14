package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.repository.ReservationRepository;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.mapper.ReservationMapper;
import java.util.List;
import java.time.LocalDate;
@Service
@RequiredArgsConstructor
public class Ireservationserviceimp implements Ireservationservice {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Reservation introuvable : " + id));
    }

    @Override
    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Long id, Reservation reservation) {
        Reservation existant = findById(id);
        existant.setDateDebut(reservation.getDateDebut());
        existant.setDateFin(reservation.getDateFin());
        existant.setStatut(reservation.getStatut());
        existant.setClient(reservation.getClient());
        existant.setVehicule(reservation.getVehicule());
        return reservationRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        findById(id);
        reservationRepository.deleteById(id);
    }
    @Override
    public List<Reservation> rechercherDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> rechercherFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }
    @Override
    public List<ReservationResponseDto> consulterReservations() {
        return reservationMapper.toDtoList(reservationRepository.findAll());
    }

    @Override
    public List<ReservationResponseDto> consulterReservationsParClient(Long idClient) {
        return reservationMapper.toDtoList(reservationRepository.getReservationsByClient(idClient));
    }
}
