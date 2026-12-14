package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Agence;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVille(String ville);            // 4
    List<Agence> findByNomEndingWith(String texte);
    // 7
    // JPQL 3
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v " +
        "GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
