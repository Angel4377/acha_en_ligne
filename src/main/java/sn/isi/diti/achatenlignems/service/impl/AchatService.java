package sn.isi.diti.achatenlignems.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.*;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.diti.achatenlignems.dao.IAchatRepository;
import sn.isi.diti.achatenlignems.dto.AchatDTO;
import sn.isi.diti.achatenlignems.entities.Achats;
import sn.isi.diti.achatenlignems.mapping.AchatMapper;
import sn.isi.diti.achatenlignems.service.IAchatService;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "achats")
public class AchatService implements IAchatService {

    private final IAchatRepository achatRepository;
    private final AchatMapper achatMapper;
    private final MessageSource messageSource;

    /* ================= GET ALL ================= */

    @Transactional(readOnly = true)
    public List<AchatDTO> getAchats() {

        return achatRepository.findAll()
                .stream()
                .map(achatMapper::toDTO)
                .collect(Collectors.toList());
    }

    /* ================= GET ONE ================= */

    @Cacheable(value = "achats", key = "#id")
    @Transactional(readOnly = true)
    public AchatDTO getAchat(Long id) {

        Achats achat = achatRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "achat.notfound",
                                new Object[]{id},
                                Locale.getDefault()
                        )
                ));

        return achatMapper.toDTO(achat);
    }

    /* ================= CREATE ================= */

    @Transactional
    public AchatDTO createAchat(AchatDTO achatDTO) {

        Achats achat = achatMapper.toEntity(achatDTO);

        return achatMapper.toDTO(
                achatRepository.save(achat)
        );
    }

    /* ================= UPDATE ================= */

    @CachePut(value = "achats", key = "#id")
    @Transactional
    public AchatDTO updateAchat(Long id, AchatDTO achatDTO) {

        Achats entity = achatRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "achat.notfound",
                                new Object[]{id},
                                Locale.getDefault()
                        )
                ));

        entity.setQuantity(achatDTO.getQuantity());
        entity.setDateP(achatDTO.getDateP());

        return achatMapper.toDTO(
                achatRepository.save(entity)
        );
    }

    /* ================= DELETE ================= */

    @CacheEvict(value = "achats", key = "#id")
    @Transactional
    public void deleteAchat(Long id) {

        Achats entity = achatRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "achat.notfound",
                                new Object[]{id},
                                Locale.getDefault()
                        )
                ));

        achatRepository.delete(entity);
    }
}
