package sn.isi.diti.achatenlignems.service;

import sn.isi.diti.achatenlignems.dto.AchatDTO;
import sn.isi.diti.achatenlignems.dto.ProduitDTO;

import java.util.List;

public interface IAchatService {
    List<AchatDTO> getAchats();

    AchatDTO getAchat(Long id);

    AchatDTO createAchat(AchatDTO achatDTO);

    AchatDTO updateAchat(Long id, AchatDTO achatDTO);

    void deleteAchat(Long id);;
}
