
package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Agence;
import tn.esprit.atelier1.web.dto.AgenceRequestDTO;
import tn.esprit.atelier1.web.dto.AgenceResponseDTO;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AgenceMapper {

    AgenceResponseDTO toResponseDTO(Agence agence);

    Agence toEntity(AgenceRequestDTO agenceDTO);
}
