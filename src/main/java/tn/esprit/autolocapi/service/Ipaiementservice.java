package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Paiement;

import java.util.List;

public interface Ipaiementservice {
    List<Paiement> findAll();
    Paiement findById(Long id);
    Paiement save(Paiement paiement);
    Paiement update(Long id, Paiement paiement);
    void deleteById(Long id);
}
