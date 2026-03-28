package sn.isi.diti.achatenlignems.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.*;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.diti.achatenlignems.dao.IVenteRepository;
import sn.isi.diti.achatenlignems.dto.VenteDTO;
import sn.isi.diti.achatenlignems.entities.Ventes;
import sn.isi.diti.achatenlignems.mapping.VenteMapper;
import sn.isi.diti.achatenlignems.service.IVenteService;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

    @Service
    @RequiredArgsConstructor
    @CacheConfig(cacheNames = "ventes")
    public class VenteService implements IVenteService {

        private final IVenteRepository venteRepository;
        private final VenteMapper venteMapper;
        private final MessageSource messageSource;

        /* ================= GET ALL ================= */

        @Transactional(readOnly = true)
        public List<VenteDTO> getVentes() {

            return venteRepository.findAll()
                    .stream()
                    .map(venteMapper::toDTO)
                    .collect(Collectors.toList());
        }

        /* ================= GET ONE ================= */

        @Cacheable(value = "ventes", key = "#id")
        @Transactional(readOnly = true)
        public VenteDTO getVente(Long id) {

            Ventes vente = venteRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException(
                            messageSource.getMessage(
                                    "vente.notfound",
                                    new Object[]{id},
                                    Locale.getDefault()
                            )
                    ));

            return venteMapper.toDTO(vente);
        }

        /* ================= CREATE ================= */

        @Transactional
        public VenteDTO createVente(VenteDTO venteDTO) {

            Ventes vente = venteMapper.toEntity(venteDTO);

            return venteMapper.toDTO(
                    venteRepository.save(vente)
            );
        }

        /* ================= UPDATE ================= */

        @CachePut(value = "ventes", key = "#id")
        @Transactional
        public VenteDTO updateVente(Long id, VenteDTO venteDTO) {

            Ventes entity = venteRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException(
                            messageSource.getMessage(
                                    "vente.notfound",
                                    new Object[]{id},
                                    Locale.getDefault()
                            )
                    ));

            entity.setQuantity(venteDTO.getQuantity());
            entity.setDateP(venteDTO.getDateP());

            return venteMapper.toDTO(
                    venteRepository.save(entity)
            );
        }

        /* ================= DELETE ================= */

        @CacheEvict(value = "ventes", key = "#id")
        @Transactional
        public void deleteVente(Long id) {

            Ventes entity = venteRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException(
                            messageSource.getMessage(
                                    "vente.notfound",
                                    new Object[]{id},
                                    Locale.getDefault()
                            )
                    ));

            venteRepository.delete(entity);
        }

}
