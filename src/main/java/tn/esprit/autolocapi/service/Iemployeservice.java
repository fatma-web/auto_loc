package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Employe;

import java.util.List;

public interface Iemployeservice {
    List<Employe> findAll();
    Employe findById(Long id);
    Employe save(Employe employe);
    Employe update(Long id, Employe employe);
    void deleteById(Long id);
    Employe desaffecterEmploye(Long idEmploye);
    Employe affecterEmploye(Long idEmploye, Long idAgence);
}
