package tn.esprit.autolocapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.Ivehiculeservice;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VehiculeController.class)
class VehiculeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Ivehiculeservice vehiculeService;

    private static final String JSON_VEHICULE = """
            {
              "immatriculation": "123 TUN 4567",
              "marque": "Renault",
              "modele": "Clio",
              "categorie": "CITADINE",
              "tarifJournalier": 80.0,
              "statut": "DISPONIBLE"
            }
            """;

    private Vehicule creerVehicule(Long id, String marque, String modele) {
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        v.setImmatriculation("123 TUN 4567");
        v.setMarque(marque);
        v.setModele(modele);
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setTarifJournalier(new BigDecimal("80.0"));
        v.setStatut(StatutVehicule.DISPONIBLE);
        return v;
    }

    @Test
    void getAllVehicules_returns200() throws Exception {
        when(vehiculeService.findAll()).thenReturn(List.of(
            creerVehicule(1L, "Renault", "Clio"),
            creerVehicule(2L, "Peugeot", "208")));

        mockMvc.perform(get("/api/vehicules"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].marque").value("Renault"))
            .andExpect(jsonPath("$[1].marque").value("Peugeot"));
    }

    @Test
    void getVehiculeById_returns200() throws Exception {
        when(vehiculeService.findById(1L)).thenReturn(creerVehicule(1L, "Renault", "Clio"));

        mockMvc.perform(get("/api/vehicules/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.idVehicule").value(1))
            .andExpect(jsonPath("$.marque").value("Renault"))
            .andExpect(jsonPath("$.statut").value("DISPONIBLE"));
    }

    @Test
    void getVehiculesByStatut_returns200() throws Exception {
        when(vehiculeService.findByStatut(StatutVehicule.DISPONIBLE))
            .thenReturn(List.of(creerVehicule(1L, "Renault", "Clio")));

        mockMvc.perform(get("/api/vehicules/statut/DISPONIBLE"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].statut").value("DISPONIBLE"));
    }

    @Test
    void getVehiculesByAgence_returns200() throws Exception {
        when(vehiculeService.findByAgence(5L))
            .thenReturn(List.of(creerVehicule(1L, "Renault", "Clio")));

        mockMvc.perform(get("/api/vehicules/agence/5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].modele").value("Clio"));
    }

    @Test
    void createVehicule_returns200() throws Exception {
        when(vehiculeService.save(any(Vehicule.class)))
            .thenReturn(creerVehicule(1L, "Renault", "Clio"));

        mockMvc.perform(post("/api/vehicules")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON_VEHICULE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.idVehicule").value(1))
            .andExpect(jsonPath("$.marque").value("Renault"));
    }

    @Test
    void updateVehicule_returns200() throws Exception {
        when(vehiculeService.update(eq(1L), any(Vehicule.class)))
            .thenReturn(creerVehicule(1L, "Renault", "Megane"));

        mockMvc.perform(put("/api/vehicules/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON_VEHICULE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.modele").value("Megane"));
    }

    @Test
    void deleteVehicule_returns200() throws Exception {
        mockMvc.perform(delete("/api/vehicules/1"))
            .andExpect(status().isOk());

        verify(vehiculeService).deleteById(1L);
    }
}
