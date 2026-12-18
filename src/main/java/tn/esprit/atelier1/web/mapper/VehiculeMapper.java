package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Vehicule;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface VehiculeMapper {

    @Mapping(target = "agence", source = "agence")
    @Mapping(target = "equipements", source = "equipements")
    VehiculeResponseDTO toResponseDTO(Vehicule vehicule);
}