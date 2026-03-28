package sn.isi.diti.achatenlignems.mapping;

import org.mapstruct.Mapper;
import sn.isi.diti.achatenlignems.dto.AchatDTO;
import sn.isi.diti.achatenlignems.entities.Achats;


    @Mapper(componentModel = "spring")
    public interface AchatMapper {

        AchatDTO toDTO(Achats achat);

        Achats toEntity(AchatDTO dto);

}
