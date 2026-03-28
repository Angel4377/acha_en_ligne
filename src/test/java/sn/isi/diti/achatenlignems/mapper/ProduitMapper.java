package sn.isi.diti.achatenlignems.mapper;


import sn.isi.diti.achatenlignems.dto.ProduitDTO;
import sn.isi.diti.achatenlignems.entities.Produits;

@Mapper
    public interface ProduitMapper {
        ProduitDTO toProduit(Produits produitEntity);
        Produits fromProduit(Produits produit);
    }

