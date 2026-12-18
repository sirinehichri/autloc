
package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Client;
import tn.esprit.atelier1.web.dto.ClientRequestDTO;
import tn.esprit.atelier1.web.dto.ClientResponseDTO;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ClientMapper {

    ClientResponseDTO toResponseDTO(Client client);

    Client toEntity(ClientRequestDTO clientDTO);
}
