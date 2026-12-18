
package tn.esprit.atelier1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.atelier1.domain.Equipement;
import tn.esprit.atelier1.web.dto.EquipementRequestDTO;
import tn.esprit.atelier1.web.dto.EquipementResponseDTO;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface EquipementMapper {

    EquipementResponseDTO toResponseDTO(Equipement equipement);

    Equipement toEntity(EquipementRequestDTO equipementDTO);
}
