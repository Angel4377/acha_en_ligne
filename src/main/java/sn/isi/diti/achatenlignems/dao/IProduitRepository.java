package sn.isi.diti.achatenlignems.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.diti.achatenlignems.entities.Produits;

import java.util.Optional;

public interface IProduitRepository extends JpaRepository<Produits, String> {
    Optional<Produits> findByRef(String ref);
}
