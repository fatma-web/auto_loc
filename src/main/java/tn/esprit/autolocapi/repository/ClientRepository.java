package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Client;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // JPQL 4
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r " +
        "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
