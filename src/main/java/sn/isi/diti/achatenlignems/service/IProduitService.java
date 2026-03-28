package sn.isi.diti.achatenlignems.service;
import sn.isi.diti.achatenlignems.dto.ProduitDTO;


import java.util.List;

public interface IProduitService {
    List<ProduitDTO> getProduits();
    ProduitDTO getProduit(String ref);
    ProduitDTO createProduit(ProduitDTO produit);
    ProduitDTO updateProduit(String ref, ProduitDTO produit);
    void deleteProduit(String ref);

}
