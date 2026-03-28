package sn.isi.diti.achatenlignems.service;
import sn.isi.diti.achatenlignems.dto.VenteDTO;

import java.util.List;

public interface IVenteService {
    List<VenteDTO> getVentes();

    VenteDTO getVente(Long id);

    VenteDTO createVente(VenteDTO venteDTO);

    VenteDTO updateVente(Long id, VenteDTO venteDTO);

    void deleteVente(Long id);

}
