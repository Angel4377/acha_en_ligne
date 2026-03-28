package sn.isi.diti.achatenlignems.mapping;

import sn.isi.diti.achatenlignems.dto.ProduitDTO;
import sn.isi.diti.achatenlignems.entities.Produits;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ProduitMapper {

   ProduitDTO toProduitDTO(Produits produits);
    Produits fromProduits(Produits produits);

    Produits toProduit(ProduitDTO produitDTO);
}

