package sn.isi.diti.achatenlignems.controller;
import sn.isi.diti.achatenlignems.dto.ProduitDTO;
import sn.isi.diti.achatenlignems.service.impl.ProduitService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    /* ================= GET ALL ================= */

    @GetMapping
    public ResponseEntity<List<ProduitDTO>> getProduits() {
        return ResponseEntity.ok(produitService.getProduits());
    }

    /* ================= GET ONE ================= */

    @GetMapping("/{ref}")
    public ResponseEntity<ProduitDTO> getProduit(@PathVariable String ref) {
        return ResponseEntity.ok(produitService.getProduit(ref));
    }

    /* ================= CREATE ================= */

    @PostMapping
    public ResponseEntity<ProduitDTO> createProduit(@Valid @RequestBody ProduitDTO produitDTO) {

        ProduitDTO produit = produitService.createProduit(produitDTO);

        return new ResponseEntity<>(produit, HttpStatus.CREATED);
    }

    /* ================= UPDATE ================= */

    @PutMapping("/{ref}")
    public ResponseEntity<ProduitDTO> updateProduit(
            @PathVariable String ref,
            @Valid @RequestBody ProduitDTO produitDTO) {

        return ResponseEntity.ok(produitService.updateProduit(ref, produitDTO));
    }

    /* ================= DELETE ================= */

    @DeleteMapping("/{ref}")
    public ResponseEntity<String> deleteProduit(@PathVariable String ref) {

        produitService.deleteProduit(ref);

        return ResponseEntity.ok(
                "Le produit avec la référence : " + ref + " est supprimé avec succès");
    }

    /* ================= PAGINATION ================= */

//    @GetMapping("/paginated")
//    public ResponseEntity<Page<ProduitDTO>> getProduitsPaginated(Pageable pageable) {
//
//        return ResponseEntity.ok(produitService.findAll(pageable));


}
