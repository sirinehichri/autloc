package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Paiement;
import tn.esprit.atelier1.web.dto.PaiementResponseDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaiementMapper {

    @Mapping(target = "contrat", source = "contrat")
    PaiementResponseDTO toResponseDTO(Paiement paiement);
}