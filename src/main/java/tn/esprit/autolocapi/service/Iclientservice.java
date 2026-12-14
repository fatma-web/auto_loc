package tn.esprit.autolocapi.service;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.domain.Client;

import java.util.List;

public interface Iclientservice {
    List<Client> findAll();
    Client findById(Long id);
    Client save(Client client);
    Client update(Long id, Client client);
    void deleteById(Long id);
    List<Object[]> countReservationsByClient();
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto consulterClient(Long id);
}
