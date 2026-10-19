package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Contrat;

import java.util.List;

public interface Icontratservice {
    List<Contrat> findAll();
    Contrat findById(Long id);
    Contrat save(Contrat contrat);
    Contrat update(Long id, Contrat contrat);
    void deleteById(Long id);
}
