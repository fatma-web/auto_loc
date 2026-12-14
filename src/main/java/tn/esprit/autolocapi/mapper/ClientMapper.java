package tn.esprit.autolocapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClientMapper {

    // DTO reçu -> entité (pour l'ajout)
    Client toEntity(ClientRequestDto dto);

    // Entité -> DTO renvoyé (pour la consultation)
    ClientResponseDto toDto(Client client);
}
