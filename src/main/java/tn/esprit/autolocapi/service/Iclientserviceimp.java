package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Iclientserviceimp implements Iclientservice {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client findById(Long id) {
        return clientRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Client introuvable : " + id));
    }

    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client update(Long id, Client client) {
        Client existant = findById(id);
        existant.setNom(client.getNom());
        existant.setPrenom(client.getPrenom());
        existant.setEmail(client.getEmail());
        existant.setTelephone(client.getTelephone());
        existant.setNumPermis(client.getNumPermis());
        existant.setDateInscription(client.getDateInscription());
        return clientRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        findById(id);
        clientRepository.deleteById(id);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepository.countReservationsByClient();
    }

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        client.setDateInscription(LocalDate.now());
        Client sauvegarde = clientRepository.save(client);
        return clientMapper.toDto(sauvegarde);
    }

    @Override
    public ClientResponseDto consulterClient(Long id) {
        return clientMapper.toDto(findById(id));
    }
}
