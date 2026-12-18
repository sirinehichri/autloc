package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Contrat;
import tn.esprit.atelier1.web.dto.ContratResponseDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContratMapper {

    @Mapping(target = "reservation", source = "reservation")
    ContratResponseDTO toResponseDTO(Contrat contrat);
}