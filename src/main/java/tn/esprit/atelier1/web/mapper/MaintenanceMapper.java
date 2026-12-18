package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Maintenance;
import tn.esprit.atelier1.web.dto.MaintenanceResponseDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaintenanceMapper {

    @Mapping(target = "vehicule", source = "vehicule")
    MaintenanceResponseDTO toResponseDTO(Maintenance maintenance);
}