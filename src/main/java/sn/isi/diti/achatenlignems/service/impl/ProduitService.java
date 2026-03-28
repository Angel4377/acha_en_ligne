package sn.isi.diti.achatenlignems.service.impl;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.isi.diti.achatenlignems.dao.IProduitRepository;
import sn.isi.diti.achatenlignems.dto.ProduitDTO;
import sn.isi.diti.achatenlignems.entities.Produits;
import sn.isi.diti.achatenlignems.mapping.ProduitMapper;
import sn.isi.diti.achatenlignems.service.IProduitService;


import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "produits")
public class ProduitService implements IProduitService{

    private final IProduitRepository iProduitRepository;
    private final ProduitMapper produitMapper;
    private final MessageSource messageSource;

    /* ================= GET ALL ================= */

    @Transactional(readOnly = true)
    public List<ProduitDTO> getProduits() {
        return iProduitRepository.findAll()
                .stream()
                .map(produitMapper::toProduitDTO)
                .collect(Collectors.toList());
    }

    /* ================= GET ONE ================= */

    @Cacheable(value = "produits", key = "#ref")
    @Transactional(readOnly = true)
    public ProduitDTO getProduit(String ref) {

        Produits produit = iProduitRepository.findById(ref)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "produit.notfound",
                                new Object[]{ref},
                                Locale.getDefault())));

        return produitMapper.toProduitDTO(produit);
    }

    /* ================= CREATE ================= */

    @Transactional
    public ProduitDTO createProduit(ProduitDTO produitDTO) {

        Optional<Produits> entity = iProduitRepository.findById(produitDTO.getRef());

        if (entity.isPresent()) {
            throw new RuntimeException(
                    messageSource.getMessage(
                            "produit.exists",
                            new Object[]{produitDTO.getRef()},
                            Locale.getDefault()));
        }

        Produits produit = produitMapper.toProduit(produitDTO);

        return produitMapper.toProduitDTO(
                iProduitRepository.save(produit)
        );
    }

    /* ================= UPDATE ================= */

    @CachePut(value = "produits", key = "#ref")
    @Transactional
    public ProduitDTO updateProduit(String ref, ProduitDTO produitDTO) {

        Produits entity = iProduitRepository.findById(ref)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "produit.notfound",
                                new Object[]{ref},
                                Locale.getDefault())));

        entity.setName(produitDTO.getName());
        entity.setStock(produitDTO.getStock());

        return produitMapper.toProduitDTO(
                iProduitRepository.save(entity)
        );
    }

    /* ================= DELETE ================= */

    @CacheEvict(value = "produits", key = "#ref")
    @Transactional
    public void deleteProduit(String ref) {

        Produits entity = iProduitRepository.findById(ref)
                .orElseThrow(() -> new EntityNotFoundException(
                        messageSource.getMessage(
                                "produit.notfound",
                                new Object[]{ref},
                                Locale.getDefault())));

        iProduitRepository.delete(entity);
    }




    }

