package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByAgenceIdAgence(Long idAgence);

    // Partie I - Recherches simples
    List<Vehicule> findByMarque(String marque);                        // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);       // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                // 3

    // Partie II - Recherches partielles
    List<Vehicule> findByMarqueContaining(String texte);               // 5
    List<Vehicule> findByModeleStartingWith(String texte);             // 6

    // Partie III - Comparaisons numériques
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);       // 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);          // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);  // 10

    // Partie IV - Combinaison de critères
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);              // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);   // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);  // 13

    // Partie VI - Tri
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);  // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                         //
    // 18
    // JPQL 1
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
