package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Reservation;
import tn.esprit.atelier1.web.dto.ReservationResponseDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReservationMapper {

    @Mapping(target = "vehicule", source = "vehicule")
    @Mapping(target = "client", source = "client")
    @Mapping(target = "contrat", source = "contrat")
    ReservationResponseDTO toResponseDTO(Reservation reservation);
}