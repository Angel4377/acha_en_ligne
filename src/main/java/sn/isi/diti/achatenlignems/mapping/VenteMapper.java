package sn.isi.diti.achatenlignems.mapping;


import org.mapstruct.Mapper;
import sn.isi.diti.achatenlignems.dto.VenteDTO;
import sn.isi.diti.achatenlignems.entities.Ventes;

@Mapper(componentModel = "spring")
    public interface VenteMapper {

        VenteDTO toDTO(Ventes vente);

        Ventes toEntity(VenteDTO dto);

}
