package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Equipement;

import java.util.List;

public interface Iequipementservice {
    List<Equipement> findAll();
    Equipement findById(Long id);
    Equipement save(Equipement equipement);
    Equipement update(Long id, Equipement equipement);
    void deleteById(Long id);
}
